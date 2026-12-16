import java.util.Queue;
import java.util.LinkedList;

/**
 * Represents the Stock in the game of solitaire.
 *
 * @author Raghav Khandelwal
 */
public class Stock implements Game {
    private Queue<Card> Stock;

    /**
     * Constructs a Stock object.
     */
    public Stock(){
        this.Stock = new LinkedList<Card>();
    }

    @Override
    public boolean isValidPlacement(Card c) {
        return false;
    }

    /**
     * Getter method for the value of the card.
     *
     * @return the point value of the card
     */
    @Override
    public Card getTopCard() {
        return Stock.peek();
    }

    /**
     * Adds Card object to the Stock object.
     *
     * @param c The Card object being added.
     */
    @Override
    public void addCard(Card c) {
        Stock.offer(c);
    }

    /**
     * Removes Card object to the Stock object.
     *
     * @return The removed Card Object.
     */
    @Override
    public Card removeCard() {
        return Stock.poll();
    }

    /**
     * Returns the size of the Stock.
     *
     * @return the size of Stock object
     */
    public int size(){
        return Stock.size();
    }
}