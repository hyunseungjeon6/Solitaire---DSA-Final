import java.util.random.*;
public static void main(String[] args) {
    //Set up the tables
    Table[] tables = new Table[7];
    for (int i = 0; i < tables.length; i++) {
        tables[i] = new Table();
    }
    //Set up the foundations
    Foundation[] foundations = new Foundation[4];
    for (int i = 0; i < foundations.length; i++) {
        foundations[i] = new Foundation();
    }
    //Set up stock (waste = the three visible cards)
    Stock stock =  new Stock();
    Stock waste = new Stock();
    //Set up the 52 cards
    String[] types = {"♠","♣","♡","♢"};
    ArrayList<Card> cards = new ArrayList<>();
    for (int i = 0; i < types.length; i++) {
        for (int j = 1; j <= 13; j++) {
            if (i<2){
                cards.add(new Card(types[i],"Black",j));
            }else{
                cards.add(new Card(types[i],"Red",j));
            }

        }
    }
    //randomize
    Collections.shuffle(cards, new Random());
    //print the cards in order
    for (int i = 0; i < cards.size(); i++) {
        System.out.println(cards.get(i).toString());
    }
    //add specific numbers to tables
    for (int i = 0; i < tables.length; i++) {
        for (int j = 0; j<i+1; j++){
            tables[i].addCard(cards.removeLast());
        }
    }
    //add remaining cards to the stock
    for (int i = 0; i < cards.size(); i++) {
        stock.addCard(cards.removeLast());
    }
    Tester.fourequalsfour();
}