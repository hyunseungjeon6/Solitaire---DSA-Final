import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Stock implements Game {
    private Queue<Card> stock = new LinkedList<Card>();

    @Override
    public boolean isValidPlacement(Card c) {
        return false;
    }

    @Override
    public Card getTopCard() {
        return stock.peek();
    }

    @Override
    public void addCard(Card c) {
        stock.offer(c);
    }

    @Override
    public Card removeCard() {
        return stock.poll();
    }
}