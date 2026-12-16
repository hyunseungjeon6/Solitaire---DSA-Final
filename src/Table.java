import java.util.Stack;

public class Table implements Game{
    private Stack<Card> Table;

    public Table(){
        this.Table = new Stack<Card>();
    }

    @Override
    public boolean isValidPlacement(Card c) {
        return !getTopCard().getColor().equals(c.getColor())&&getTopCard().getValue()==c.getValue()+1;
    }

    @Override
    public Card getTopCard() {
        return Table.peek();
    }

    @Override
    public void addCard(Card c) {
        Table.push(c);
    }

    @Override
    public Card removeCard() {
        return Table.pop();
    }
}
