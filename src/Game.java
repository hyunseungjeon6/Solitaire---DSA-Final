import java.util.Stack;

public interface Game<T> {
    public boolean isValidPlacement();
    public Card getTopCard(T origin);
    public void addCard(Card c, T destination);
    public Card removeCard(T origin);
}
