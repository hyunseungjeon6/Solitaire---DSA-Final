import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main{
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

        //add specific number of cards to each table, reveals the last card
        for (int i = 0; i < tables.length; i++) {
            for (int j = 0; j<i+1; j++){
                tables[i].addCard(cards.removeLast());
            }
            tables[i].getTopCard().setVisiblity(true);
        }
        //add remaining cards to the stock
        for (int i = 0; i < cards.size()-3; i++) {
            stock.addCard(cards.removeLast());
        }
        for (int i = 0; i < 3; i++) {
            waste.addCard(cards.removeFirst());
        }
        for (int i = 0; i < 3; i++) {
            Card c = waste.removeCard();
            c.setVisiblity(true);
            waste.addCard(c);
        }
        Scanner scanner = new Scanner(System.in);
        run: while(true){
            printGame(stock,waste,tables,foundations);
            System.out.println("Pick an action: ");
            System.out.println("1. Move card(s) from table to table");
            System.out.println("2. Move card from table to foundation");
            System.out.println("3. Move card from waste to table");
            System.out.println("4. Move card from waste to foundation");
            System.out.println("5. Shuffle through stock");
            System.out.println("6. Exit");
            String input = scanner.nextLine();
            int choice = Integer.parseInt(input);
            switch (choice) {
                case 1:
                    System.out.println("Table to move from (1-7): ");
                    input = scanner.nextLine();
                    int origin1 = Integer.parseInt(input)-1;
                    System.out.println("Number of cards: ");
                    input = scanner.nextLine();
                    int count = Integer.parseInt(input);
                    System.out.println("Table to move to (1-7): ");
                    input = scanner.nextLine();
                    int target = Integer.parseInt(input)-1;

                    if (tables[origin1].size()>=count){
                        Table temp = new Table();
                        for (int i = 0; i < count; i++) {
                            temp.addCard(tables[origin1].removeCard());
                        }
                        if (tables[target].size() == 0){
                            if (temp.getTopCard().getValue()==13){
                                for (int i = 0; i < count; i++) {
                                    tables[target].addCard(temp.removeCard());
                                }
                                if (tables[origin1].size() != 0){
                                    tables[origin1].getTopCard().setVisiblity(true);
                                }
                            }
                        }else if (tables[target].isValidPlacement(temp.getTopCard())){
                            for (int i = 0; i < count; i++) {
                                tables[target].addCard(temp.removeCard());
                            }
                            if (tables[origin1].size() != 0){
                                tables[origin1].getTopCard().setVisiblity(true);
                            }
                        }else{
                            for (int i = 0; i < count; i++) {
                                tables[origin1].addCard(temp.removeCard());
                            }
                            System.out.println("Invalid placement");
                        }
                    }else{
                        System.out.println("Not enough cards");
                    }
                    break;
                case 2:
                    System.out.println("Table to move from (1-7): ");
                    input = scanner.nextLine();
                    int origin2 = Integer.parseInt(input)-1;
                    boolean found2 = false;
                    if (tables[origin2].size() == 0){
                        System.out.println("Table empty");
                    }else{
                        for (int i = 0; i<foundations.length; i++){
                            if (foundations[i].isValidPlacement(tables[origin2].getTopCard())){
                                found2 = true;
                                foundations[i].addCard(tables[origin2].removeCard());
                                if (tables[origin2].size() != 0){
                                    tables[origin2].getTopCard().setVisiblity(true);
                                }
                                break;
                            }
                        }
                        if (!found2){
                            System.out.println("Invalid placement");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Table to move to (1-7): ");
                    input = scanner.nextLine();
                    int target3 = Integer.parseInt(input)-1;
                    if (waste.size() == 0){
                        System.out.println("Waste empty");
                    }else if (tables[target3].size() == 0){
                        if (waste.getTopCard().getValue()==13){
                            tables[target3].addCard(waste.removeCard());
                        }
                    }else if (tables[target3].isValidPlacement(waste.getTopCard())){
                        tables[target3].addCard(waste.removeCard());
                        if (stock.size() != 0){
                            stock.getTopCard().setVisiblity(true);
                            waste.addCard(stock.removeCard());
                        }
                    }
                    break;
                case 4:
                    boolean found4 = false;
                    if (waste.size() == 0){
                        System.out.println("Waste empty");
                    }else{
                        for (int i = 0; i<foundations.length; i++){
                            if (foundations[i].isValidPlacement(waste.getTopCard())){
                                found4 = true;
                                foundations[i].addCard(waste.removeCard());
                                if (stock.size() != 0){
                                    stock.getTopCard().setVisiblity(true);
                                    waste.addCard(stock.removeCard());
                                }
                                break;
                            }
                        }
                        if (!found4) {
                            System.out.println("Invalid placement");
                        }
                    }
                    break;
                case 5:
                    if (stock.size() != 0){
                        stock.getTopCard().setVisiblity(true);
                        waste.addCard(stock.removeCard());
                        waste.getTopCard().setVisiblity(false);
                        stock.addCard(waste.removeCard());
                    }else{
                        System.out.println("Stock empty");
                    }
                    break;
                case 6:
                    break run;
            }
        }
    }

    /**
     * Prints the updated game after each move.
     *
     * @param stock The Stock deck
     * @param waste The Waste
     * @param tables The array of all decks on Tableau
     * @param foundations The array of all decks on Foundation
     */
    public static void printGame(Stock stock, Stock waste, Table[] tables, Foundation[] foundations){
        System.out.println("Stock: ");
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < stock.size(); i++) {
            s.append("▊");
        }
        System.out.println(s);
        System.out.println("Waste: ");
        s = new StringBuilder();
        Stock temp1 = new Stock();
        int size1 = waste.size();
        for  (int i = 0; i < size1; i++) {
            s.append(waste.getTopCard().toString());
            temp1.addCard(waste.removeCard());
        }
        System.out.println(s);
        for (int i = 0; i < size1; i++){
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
            for (int k = 0; k < size; k++){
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
            for (int k = 0; k < size; k++){
                foundations[i].addCard(temp.removeCard());
            }
            s = new StringBuilder();
        }


    }
}
