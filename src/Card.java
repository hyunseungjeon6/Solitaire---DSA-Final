public class Card {
    private String name;
    private String color;
    private int value;
    private boolean isVisible;

    public Card(String name, String color, int value, boolean isVisible) {
        this.name = name;
        this.color = color;
        this.value = value;
        this.isVisible = isVisible;
    }

    public int getValue() {
        return this.value;
    }

    public String getColor() {
        return this.color;
    }

    public String getName() {
        return this.name;
    }

    public boolean getVisibility() {
        return this.isVisible;
    }

    public void setVisiblity(boolean input){
        this.isVisible = input;
    }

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