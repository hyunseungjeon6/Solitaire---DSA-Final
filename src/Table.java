import java.util.Stack;

public class Table implements Game{
    private Stack<Card> Table = new Stack();

    @Override
    public boolean isValidPlacement() {
        return false;
    }

    @Override
    public Card getTopCard(Object origin) {
        return null;
    }

    @Override
    public void addCard(Card c) {

    }

    @Override
    public Card removeCard() {
        return null;
    }

    @Override
    public void moveCard(Card c, Object destination) {

    }
}
