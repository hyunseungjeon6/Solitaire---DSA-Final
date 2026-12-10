public interface Game {
    public boolean isValidPlacement();
    public Card getTopCard();
    public void addCard();
    public Card removeCard();
    public void moveCard(Card c, T destination);

}
