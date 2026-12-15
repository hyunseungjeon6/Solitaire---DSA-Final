public static void main(String[] args) {
    Table[] tables = new Table[7];
    for (int i = 0; i < tables.length; i++) {
        tables[i] = new Table();
    }
    Foundation[] foundations = new Foundation[4];
    for (int i = 0; i < foundations.length; i++) {
        foundations[i] = new Foundation();
    }
    Stock deck =  new Stock();
    Stock visible = new Stock();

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
    System.out.println(cards.get(51).toString());

}