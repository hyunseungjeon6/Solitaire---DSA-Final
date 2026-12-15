import java.util.Stack;

public class Foundation implements Game{
    private Stack<Card> Foundation;

    public Foundation(){
        this.Foundation = new Stack<Card>();
    }

    @Override
    public boolean isValidPlacement(Card c) {
        if(c.getColor().equals("Red")){
            if((Foundation.peek().getColor()).equals("Black")){
                return c.getValue() == Foundation.peek().getValue() + 1;
            }
            else{
                return false;
            }
        }
        if(c.getColor().equals("Black")){
            if((Foundation.peek().getColor()).equals("Red")){
                return c.getValue() == Foundation.peek().getValue() + 1;
            }
            else{
                return false;
            }
        }
        return false;
    }@Override

    public Card getTopCard() {
        return Foundation.peek();
    }

    @Override
    public void addCard(Card c) {
        Foundation.push(c);
    }

    @Override
    public Card removeCard() {
        return Foundation.pop();
    }
}