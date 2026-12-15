public static void main(String[] args) {
    Table[] tables = new Table[7];
    for (int i = 0; i < tables.length; i++) {
        tables[i] = new Table();
    }
    Card c = new Card("QueenSpades","",0);
    tables[0].addCard(c);
    System.out.println(tables[0].getTopCard().getName());
}