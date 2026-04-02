package blackjackSara;
import java.util.*;

public class Hand {
	public String name;
	public ArrayList<Card> hand = new ArrayList<Card>();
	int value;
	
	/* 
	 * Constructor that makes an instance of the Hand Class with two cards already in the hand
	 * @param String name		the name associated with the hand
	 * @param Card c1			the first card drawn
	 * @param Card c2			the second card drawn
	 * 
	 */
	public Hand(String name, Card c1, Card c2) {
		this.name = name;
		hand.add(c1);
		hand.add(c2);
		// calculates the value of the hand
		value = c1.value + c2.value;
	}
	
	/* 
	 * Adds a card to the hand
	 * @param Card c	the Card being added to the hand
	 * 
	 */
	public void add(Card c) {
		hand.add(c);
		value += c.value;
	}
	
	/* 
	 * Returns a String representation of the hand
	 * @return String		the string representation of the hand
	 * 
	 */
	public String toString() {
		String handStr = name + "'s Hand: " + value + "\n";
		
		for (Card i : hand) {
			handStr += i + "\n";
		}
		
		return handStr;
	}
}
