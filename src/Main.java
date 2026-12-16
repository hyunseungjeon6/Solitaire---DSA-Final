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
                cards.add(new Card(types[i],"Black",j, true));
            }else{
                cards.add(new Card(types[i],"Red",j, true));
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
    Stock temp1 = new Stock();
    int size1 = waste.size();
    for  (int i = 0; i < size1; i++) {
        s.append(waste.getTopCard().toString());
        temp1.addCard(waste.removeCard());
    }
    System.out.println(s);
    for (int i = 0; i < temp1.size(); i++){
        waste.addCard(temp1.removeCard());
    }
    s = new StringBuilder();

    System.out.println("Tableau: ");
    for  (int i = 0; i < tables.length; i++) {
        Table temp = new Table();
        int size = tables[i].size();
        for  (int j = 0; j < size; j++) {
            s.append(tables[i].getTopCard().toString());
            temp.addCard(tables[i].removeCard());
        }
        System.out.println(s);
        for (int k = 0; k < temp.size(); k++){
            tables[i].addCard(temp.removeCard());
        }
        s = new StringBuilder();
    }

    System.out.println("Foundation: ");
    for  (int i = 0; i < foundations.length; i++) {
        Foundation temp = new Foundation();
        int size = foundations[i].size();
        for  (int j = 0; j < size; j++) {
            s.append(foundations[i].getTopCard().toString());
            temp.addCard(foundations[i].removeCard());
        }
        System.out.println(s);
        for (int k = 0; k < temp.size(); k++){
            foundations[i].addCard(temp.removeCard());
        }
        s = new StringBuilder();
    }


}