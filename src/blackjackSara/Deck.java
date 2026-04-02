package blackjackSara;

import java.util.*;

public class Deck {
	public ArrayList<Card> deck = new ArrayList<Card>(52);
	private static String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
	
	/* 
	 * Constructor that makes an instance of the Deck Class by adding every card to the ArrayList of Cards
	 */
	public Deck() {
		// each suit
		for (int i = 0; i < 4; i++) {
			
			// each rank
			for (int j = 0; j < 13; j++) {
				deck.add(new Card(ranks[j], i));
			}
		}
	}
	
	/* 
	 * Shuffles the ArrayList of Cards.
	 */
	public void shuffle() {
		Collections.shuffle(deck);
	}
	
	/* 
	 * Draws, returns, and deletes the first card in the deck
	 * @return Card first		the first Card in the deck
	 */
	public Card draw() {
		Card first = deck.get(0);
		deck.remove(0);
		
		return first;
	}
	
	/* 
	 * Returns a String representation of the deck
	 * @return String		the string representation of the deck
	 * 
	 */
	public String toString() {
		String deckStr = "";
		for (Card i : deck) {
			deckStr += i + "\n";
		}
		
		return deckStr;
	}
}
