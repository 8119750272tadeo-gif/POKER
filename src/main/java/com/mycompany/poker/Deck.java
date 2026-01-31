
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {
    
    private ArrayList<Card> cards;
    private ArrayList<Card> usedCards;
    
    public Deck(){
        cards = new ArrayList<>();
        usedCards = new ArrayList<>();
        initializeDeck();   
    }
    
    private void initializeDeck(){
        String[] palos = {"Treboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q","K"};
        
        for (String palo : palos){
            String color = (palo.equals("Corazones")|| palo.equals("Diamantes"))
                            ? "Rojo" : "Negro";
            for (String valor : valores){
                cards.add(new Card(palo, color,valor));
            }
                    
        }
                    
                    
    }


public void shuffle(){
    Collections.shuffle(cards);
    System.out.println("Se mezclò el Deck");
    
}
public void head(){
    if(!cards.isEmpty()){
        Card card = cards.remove(0);
        usedCards.add(card);
        
        System.out.println(card);
        System.out.println("Quedan " + cards.size() + "cartas en deck");
        
    }
}
 
public void pick(){
    if(!cards.isEmpty()){
    
     Random random = new Random();
     int index = random.nextInt(cards.size());
     
     Card card = cards.remove(index);
     usedCards.add(card);
     
     System.out.println(card);
     System.out.println("Quedan " + cards.size() + "cartas en deck");
    }
 }

public Card[] hand(){
    
    if (cards.size()<5){
        System.out.println("No hay suficientes cartas en el deck"); 
        return null;     
    }

        Card[] hand = new Card[5];

        for (int i = 0; i < 5; i++){
            hand[i] = cards.remove(0);
            usedCards.add(hand[i]);
            System.out.println(hand[i]);
        }     

 System.out.println("Quedan " + cards.size() + " cartas en deck");

        return hand;
    }
}


