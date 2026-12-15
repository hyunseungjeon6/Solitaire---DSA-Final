public interface Game {
    public boolean isValidPlacement(Card c);
    public Card getTopCard();
    public void addCard(Card c);
    public Card removeCard();
}
