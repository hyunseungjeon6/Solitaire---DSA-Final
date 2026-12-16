import java.util.Stack;

/**
 * Represents one completed deck in the Foundation in the game of solitaire.
 *
 * @author Raghav Khandelwal
 */
public class Foundation implements Game{
    private Stack<Card> Foundation;

    /**
     * Constructs a Foundation object.
     */
    public Foundation(){
        this.Foundation = new Stack<Card>();
    }

    /**
     * Checks for whether the Card being placed is being put in a valid placement.
     *
     * @param c The Card object attempting to be placed
     * @return Whether the placement is valid or not
     */
    @Override
    public boolean isValidPlacement(Card c) {
        if(c.getColor().equals("Red")){
            if((Foundation.peek().getColor()).equals("Black")){
                if(c.getValue() == Foundation.peek().getValue() + 1){
                    return (c.getName().equals(Foundation.peek().getName()));
                }
            }
            else{
                return false;
            }
        }
        if(c.getColor().equals("Black")){
            if((Foundation.peek().getColor()).equals("Red")){
                return c.getValue() == Foundation.peek().getValue() + 1;
            }
            else{
                return false;
            }
        }
        return false;
    }

    /**
     * Gets the top card of foundation.
     *
     * @return Card object at the top of the foundation
     */
    @Override
    public Card getTopCard() {
        return Foundation.peek();
    }

    /**
     * Adds card to foundation.
     *
     * @param c Card object being added to foundation
     */
    @Override
    public void addCard(Card c) {
        Foundation.push(c);
    }

    /**
     * Removes card off the top of the foundation.
     *
     * @return Card object being removed
     */
    @Override
    public Card removeCard() {
        return Foundation.pop();
    }

    /**
     * Returns size of Foundation.
     *
     * @return The size of Foundation object.
     */
    public int size(){
        return Foundation.size();
    }
}