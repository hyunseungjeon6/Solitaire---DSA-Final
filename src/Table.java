import java.util.Stack;

/**
 * Represents a Table Deck in the game of Solitaire.
 *
 * @author Peter Jeon
 */
public class Table implements Game{
    private Stack<Card> Table;

    /**
     * Constructs a new Table object.
     */
    public Table(){
        this.Table = new Stack<Card>();
    }

    /**
     * Checks for whether the Card being placed is being put in a valid placement.
     *
     * @param c The Card object attempting to be placed
     * @return Whether the placement is valid or not
     */
    @Override
    public boolean isValidPlacement(Card c) {
        if (c == null){
            return false;
        }
        return !getTopCard().getColor().equals(c.getColor())&&getTopCard().getValue()==c.getValue()+1;
    }

    /**
     * Gets the top card of Table deck.
     *
     * @return Card object at the top of the Table deck
     */
    @Override
    public Card getTopCard() {
        if (Table.isEmpty()){
            return null;
        }
        return Table.peek();
    }

    /**
     * Adds card to Table deck.
     *
     * @param c Card object being added to Table deck
     */
    @Override
    public void addCard(Card c) {
        Table.push(c);
    }

    /**
     * Removes card off the top of the Table deck.
     *
     * @return Card object being removed
     */
    @Override
    public Card removeCard() {
        if (Table.isEmpty()){
            return null;
        }
        return Table.pop();
    }

    /**
     * Returns the size of the Table.
     *
     * @return the size of Table object.
     */
    public int size(){
        return Table.size();
    }
}
