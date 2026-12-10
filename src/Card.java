public class Card {
    private String name;
    private String color;
    private int value;

    public Card(String name, String color, int value){
        this.name = name;
        this.color = color;
        this.value = value;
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

}
