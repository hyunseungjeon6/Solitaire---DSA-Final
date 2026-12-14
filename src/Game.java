public interface Game<T> {
    public boolean isValidPlacement();
    public Card getTopCard(T origin);
    public void addCard(Card c);
    public Card removeCard();
    public void moveCard(Card c, T destination);
}
