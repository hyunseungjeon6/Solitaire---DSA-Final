public interface Game<T> {
    public boolean isValidPlacement();
    public Card getTopCard(T origin);
    public void addCard(Card c, T destination);
    public Card removeCard(T origin);
    public void moveCard(Card c, T destination);
}
