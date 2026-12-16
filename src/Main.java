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
                cards.add(new Card(types[i],"Black",j, false));
            }else{
                cards.add(new Card(types[i],"Red",j, false));
            }

        }
    }

    //randomize
    Collections.shuffle(cards, new Random());

    //add specific numbers to tables
    for (int i = 0; i < tables.length; i++) {
        for (int j = 0; j<i+1; j++){
            tables[i].addCard(cards.removeLast());
        }
    }
    //add remaining cards to the stock
    for (int i = 0; i < cards.size()-3; i++) {
        stock.addCard(cards.removeLast());
    }
    for (int i = 0; i < 3; i++) {
        waste.addCard(cards.removeLast());
    }
    printGame(waste,tables,foundations);
}

public static void printGame(Stock waste, Table[] tables, Foundation[] foundations){
    System.out.println("Stock: ▊");

    System.out.println("Waste: ");
    StringBuilder s = new StringBuilder();
    for  (int i = 0; i < waste.size(); i++) {
        s.append(waste.getTopCard().toString());
    }
    System.out.println(s);
    s = new StringBuilder();
    System.out.println("Tableau: ");
    for  (int i = 0; i < tables.length; i++) {
        for  (int j = 0; j < tables[i].size(); j++) {
            s.append(tables[i].getTopCard().toString());
        }
        System.out.println(s);
        s = new StringBuilder();
    }

    System.out.println("Foundation: ");
    for  (int i = 0; i < foundations.length; i++) {
        for  (int j = 0; j < foundations[i].size(); j++) {
            s.append(foundations[i].getTopCard().toString());
        }
        System.out.println(s);
        s = new StringBuilder();
    }


}