public interface Game {
    public boolean isValidPlacement();
    public Card getTopCard();
    public void addCard(Card c);
    public Card removeCard();
}
