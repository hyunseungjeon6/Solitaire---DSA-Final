import java.util.Queue;
import java.util.LinkedList;

public class Stock implements Game<E> {
    private Queue<Card> Stock = new LinkedList<Card>();



    @Override
    public Card addCard(Card c, T destination){

    }
    /**
    public Card moveCard(Card c)(){
        if(isValidPlacement(c)){

            return true;
        }
        else{

            return false;
        }
    }
    @Override
    public boolean isValidPlacement(Card x) {

    }
    **/
}