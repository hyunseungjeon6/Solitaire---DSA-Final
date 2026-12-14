import java.util.Stack;

public class Table implements Game{
    private Stack<Card> Table;

    public Table(){
        this.Table = new Stack<>();
    }

    @Override
    public boolean isValidPlacement() {
        return false;
    }

    @Override
    public Card getTopCard(Object origin) {
        return null;
    }

    @Override
    public void addCard(Card c, Object destination) {

    }

    @Override
    public Card removeCard(Object origin) {
        return null;
    }

    @Override
    public void moveCard(Card c, Object destination) {

    }
}
