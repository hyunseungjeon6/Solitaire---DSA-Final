import java.util.Queue;
import java.util.LinkedList;

public class Stock implements Game {
    private Queue<Card> Stock;

    public Stock(){
        this.Stock = new LinkedList<Card>();
    }

    @Override
    public boolean isValidPlacement(Card c) {
        return false;
    }

    @Override
    public Card getTopCard() {
        return Stock.peek();
    }

    @Override
    public void addCard(Card c) {
        Stock.offer(c);
    }

    @Override
    public Card removeCard() {
        return Stock.poll();
    }
}