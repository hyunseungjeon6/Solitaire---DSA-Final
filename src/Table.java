import java.util.Stack;

public class Table implements Game{
    private Stack<Card> Table;

    public Table(){
        this.Table = new Stack<Card>();
    }

    @Override
    public boolean isValidPlacement() {
        return false;
    }

    @Override
    public Card getTopCard(Object origin) {
        return getTopCard(origin);
    }

    public Card getTopCard(Stack origin) {
        return (Card) origin.peek();
    }

    @Override
    public void addCard(Card c, Object destination) {
        addCard(c,destination);
    }

    public void addCard(Card c, Stack destination) {
        destination.push(c);
    }

    @Override
    public Card removeCard(Object origin) {
        return removeCard(origin);
    }

    public Card removeCard(Stack origin) {
        return (Card) origin.pop();
    }

    @Override
    public void moveCard(Card c, Object destination) {
        moveCard(c,destination);
    }
    public void moveCard(Card c, Stack destination) {
        destination.push(c);
    }
}
