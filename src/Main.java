public static void main(String[] args) {
    Table[] tables = new Table[7];
    for (int i = 0; i < tables.length; i++) {
        tables[i] = new Table();
    }
    Card c = new Card("","",0);
    tables[0].addCard(c,tables[0]);
}