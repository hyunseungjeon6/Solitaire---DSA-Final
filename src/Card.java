/**
 * Represents a Card in the game of solitaire.
 *
 * @author Raghav Khandelwal
 */
public class Card {
    private String name;
    private String color;
    private int value;

    /**
     * Constructs Card object.
     *
     * @param name the Card's type
     * @param color the Card's color
     * @param value the Card's assigned points value
     */
    public Card(String name, String color, int value){
        this.name = name;
        this.color = color;
        this.value = value;
    }

    /**
     * Getter method for the value of the card.
     *
     * @return the point value of the card
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Getter method for the color of the card.
     *
     * @return the color of the card
     */
    public String getColor() {
        return this.color;
    }

    /**
     * Getter method for the type of the card.
     *
     * @return the type of the card
     */
    public String getName() {
        return this.name;
    }

}
