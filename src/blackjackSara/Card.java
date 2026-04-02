package blackjackSara;

public class Card {
	public String rank;
	public int value;
	public int suit;
	
	private static String[] suits = {"Diamonds", "Clubs", "Hearts", "Spades"};
	
	/* 
	 * Constructor that makes an instance of the Card Class
	 * @param String rank		the rank of the card (2, 3, 4, ... J, Q, K)
	 * @param int suit		the suit of the card
	 * 
	 */
	public Card(String rank, int suit) {
		this.rank = rank;
		this.suit = suit;
		
		// sets the value of the card according to the rank
		if ("J Q K".contains(rank)) {
			// if the rank = J, Q, K, value = 10
			value = 10;
		} else if (rank == "A"){
			// if it is an ace, value = 11
			value = 11;
		} else {
			// else the rank is a number and the value is the number
			value = Integer.parseInt(rank);
		}
	}
	
	/* 
	 * Returns a String representation of the card
	 * @return String		the string representation of the card
	 * 
	 */
	public String toString() {
		String name;
		
		switch(rank) {
			case "A" : name = "Ace"; break;
			case "J" : name = "Jack"; break;
			case "Q" : name = "Queen"; break;
			case "K" : name = "King"; break;
			default: name = value + "";
		}
		
		name += " of " + suits[suit];
		
		return name;
	}
	
}
