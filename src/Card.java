/**
 * Represents a Card in the game of Solitaire.
 *
 * @author Raghav Khandelwal
 */
public class Card {
    private String name;
    private String color;
    private int value;
    private boolean isVisible;

    /**
     * Constructs Card object
     *
     * @param name Assigned card type
     * @param color Assigned card color
     * @param value Assigned card numerical value
     * @param isVisible Assigned card visibility; whether it's flipped over ot not
     */
    public Card(String name, String color, int value, boolean isVisible) {
        this.name = name;
        this.color = color;
        this.value = value;
        this.isVisible = isVisible;
    }

    /**
     * Getter method for card value.
     *
     * @return The assigned card value
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Getter method for card color.
     *
     * @return The assigned card color
     */
    public String getColor() {
        return this.color;
    }

    /**
     * Getter method for card type.
     *
     * @return The assigned card type
     */
    public String getName() {
        return this.name;
    }

    /**
     * Getter method for card visibility.
     *
     * @return The assigned card visibility
     */
    public boolean getVisibility() {
        return this.isVisible;
    }

    /**
     * Setter method for card visibility.
     *
     * @param input Sets the visibility of the Card object.
     */
    public void setVisiblity(boolean input){
        this.isVisible = input;
    }

    /**
     * Sets up visual formatting for each Card for the console.
     *
     * @return The visual format of the Card object.
     */
    @Override
    public String toString() {
        if(!getVisibility()){
            return "▊";
        }
        if (getValue() <= 10 && getValue() != 1) {
            return getName() + getValue();
        } else {
            switch (getValue()) {
                case 1:
                    return getName() + "A";

                case 11:
                    return getName() + "J";

                case 12:
                    return getName() + "Q";

                case 13:
                    return getName() + "K";
            }
        }
        return "";
    }
}

