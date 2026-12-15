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
        if (isValidPlacement(c)){
            Table.push(c);
        }else{
            System.out.println("Invalid card placement");
        }
    }

    @Override
    public Card removeCard() {
        return Table.pop();
    }
}
