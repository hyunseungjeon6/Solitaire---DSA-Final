import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SolitaireGameTest {

    private static final String[] SUITS = {"♠", "♣", "♡", "♢"};
    private static final String[] COLORS = {"Black", "Red"};

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    // Replace SolitaireGame.class with the enclosing class name of main and printGame
    private Class<?> gameClass;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));
        gameClass = Main.class;
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private void runMainWithInput(String scriptedInput) throws Exception {
        System.setIn(new ByteArrayInputStream(scriptedInput.getBytes(StandardCharsets.UTF_8)));
        Method mainMethod = gameClass.getDeclaredMethod("main", String[].class);
        mainMethod.setAccessible(true);
        try {
            mainMethod.invoke(null, (Object) new String[0]);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception cause) {
                throw cause;
            }
            throw e;
        }
    }

    private void invokePrintGame(Stock stock, Stock waste, Table[] tables, Foundation[] foundations)
            throws Exception {
        Method printMethod = gameClass.getDeclaredMethod(
                "printGame", Stock.class, Stock.class, Table[].class, Foundation[].class);
        printMethod.setAccessible(true);
        printMethod.invoke(null, stock, waste, tables, foundations);
    }

    private String buildRandomSessionInput(Random rng, int maxTurns) {
        StringBuilder sb = new StringBuilder();
        int turns = rng.nextInt(maxTurns + 1);

        for (int t = 0; t < turns; t++) {
            int action = 1 + rng.nextInt(5);
            sb.append(action).append('\n');

            switch (action) {
                case 1 -> {
                    sb.append(1 + rng.nextInt(7)).append('\n');
                    sb.append(1 + rng.nextInt(13)).append('\n');
                    sb.append(1 + rng.nextInt(7)).append('\n');
                }
                case 2 -> sb.append(1 + rng.nextInt(7)).append('\n');
                case 3 -> sb.append(1 + rng.nextInt(7)).append('\n');
                case 4, 5 -> {
                    // No additional prompts
                }
                default -> throw new IllegalStateException("Unexpected action: " + action);
            }
        }

        sb.append("6\n");
        return sb.toString();
    }

    private Card randomCard(Random rng, boolean visible) {
        String suit = SUITS[rng.nextInt(SUITS.length)];
        String color = COLORS[rng.nextInt(COLORS.length)];
        int value = 1 + rng.nextInt(13);
        return new Card(suit, color, value, visible);
    }

    @RepeatedTest(20)
    void main_survivesRandomDealsAndRandomInputs(RepetitionInfo info) {
        Random rng = new Random(info.getCurrentRepetition() * 31L);
        String input = buildRandomSessionInput(rng, 25);

        assertDoesNotThrow(() -> runMainWithInput(input));

        String output = outContent.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Stock:"));
        assertTrue(output.contains("Waste:"));
        assertTrue(output.contains("Tableau:"));
        assertTrue(output.contains("Foundation:"));
        assertTrue(output.contains("Pick an action:"));
    }

    @RepeatedTest(25)
    void table_lifoAndSizeInvariantsHoldForAnyCards(RepetitionInfo info) {
        Random rng = new Random(info.getCurrentRepetition() * 97L);
        Table table = new Table();

        assertEquals(0, table.size());
        assertNull(table.getTopCard());
        assertNull(table.removeCard());

        int count = 1 + rng.nextInt(13);
        Card[] pushed = new Card[count];

        for (int i = 0; i < count; i++) {
            pushed[i] = randomCard(rng, rng.nextBoolean());
            table.addCard(pushed[i]);
            assertEquals(i + 1, table.size());
            assertSame(pushed[i], table.getTopCard());
        }

        for (int i = count - 1; i >= 0; i--) {
            Card popped = table.removeCard();
            assertSame(pushed[i], popped);
            assertEquals(i, table.size());
        }

        assertNull(table.getTopCard());
        assertNull(table.removeCard());
    }

    @RepeatedTest(30)
    void table_isValidPlacement_matchesRuleForAnyCardPair(RepetitionInfo info) {
        Random rng = new Random(info.getCurrentRepetition() * 131L);
        Table table = new Table();
        Card topCard = randomCard(rng, true);
        table.addCard(topCard);

        assertFalse(table.isValidPlacement(null));

        for (int i = 0; i < 12; i++) {
            Card candidate = randomCard(rng, true);
            boolean expected = !topCard.getColor().equals(candidate.getColor())
                    && topCard.getValue() == candidate.getValue() + 1;
            assertEquals(expected, table.isValidPlacement(candidate));
        }
    }

    @Test
    void table_isValidPlacement_throwsNullPointerExceptionWhenEmpty() {
        Random rng = new Random(42L);
        Table emptyTable = new Table();
        Card candidate = randomCard(rng, true);

        assertThrows(NullPointerException.class, () -> emptyTable.isValidPlacement(candidate));
    }

    @RepeatedTest(15)
    void printGame_preservesSizesAcrossRandomBoardStates(RepetitionInfo info) throws Exception {
        Random rng = new Random(info.getCurrentRepetition() * 173L);

        Stock stock = new Stock();
        Stock waste = new Stock();
        Table[] tables = new Table[7];
        Foundation[] foundations = new Foundation[4];

        int stockCount = rng.nextInt(10);
        for (int i = 0; i < stockCount; i++) {
            stock.addCard(randomCard(rng, false));
        }

        int wasteCount = rng.nextInt(4);
        for (int i = 0; i < wasteCount; i++) {
            waste.addCard(randomCard(rng, true));
        }

        int[] tableCounts = new int[tables.length];
        for (int t = 0; t < tables.length; t++) {
            tables[t] = new Table();
            tableCounts[t] = rng.nextInt(8);
            for (int c = 0; c < tableCounts[t]; c++) {
                tables[t].addCard(randomCard(rng, true));
            }
        }

        int[] foundationCounts = new int[foundations.length];
        for (int f = 0; f < foundations.length; f++) {
            foundations[f] = new Foundation();
            foundationCounts[f] = rng.nextInt(6);
            for (int c = 0; c < foundationCounts[f]; c++) {
                foundations[f].addCard(randomCard(rng, true));
            }
        }

        invokePrintGame(stock, waste, tables, foundations);

        assertEquals(stockCount, stock.size());
        assertEquals(wasteCount, waste.size());
        for (int t = 0; t < tables.length; t++) {
            assertEquals(tableCounts[t], tables[t].size());
        }
        for (int f = 0; f < foundations.length; f++) {
            assertEquals(foundationCounts[f], foundations[f].size());
        }
    }
}