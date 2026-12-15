import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Stock implements Game {
    private Queue<Card> stock = new LinkedList<Card>();
    private Queue<Card> placedStock = new LinkedList<Card>();

    @Override
    public boolean isValidPlacement() {
        return false;
    }

    @Override
    public Card getTopCard(Object origin) {
        return getTopCard(origin);
    }
    public Card getTopCard(Queue origin){
        return (Card)origin.peek();
    }

    @Override
    public void addCard(Card c, Object destination) {
        addCard(c, destination);
    }
    public void addCard(Card c, Queue destination) {
        destination.offer(stock.peek());
    }

    @Override
    public Card removeCard(Object origin) {
        return removeCard(origin);
    }
    public Card removeCard(Queue origin){
        return (Card)origin.poll();
    }
}