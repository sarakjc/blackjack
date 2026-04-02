
package blackjackSara;
import java.util.*;
public class BlackJackGame {

	/**
	 * Runs a blackjack game with a player and a dealer. The game lasts one round. 
	 * The player is given the choice to hit or stand until they bust or choose to stand, 
	 * and the dealer automatically hits until they reach 17.
	 * 
	 * @author Sara John-Chuan
	 * @date March 23 2026
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Deck deck = new Deck();
		deck.shuffle();
		int winner = 0;
		
		// sets up a hand for the dealer
		Hand dealerHand = new Hand("Dealer", deck.draw(), deck.draw());
		System.out.println(dealerHand);
		
		// sets up a hand for the player
		Hand playerHand = new Hand("Player", deck.draw(), deck.draw());
		System.out.println(playerHand);
		
		// checks if the player got blackjack
		if (playerHand.value == 21 || playerHand.value == 22) {
			winner = 1;
			System.out.println("You got Blackjack! \nPress Enter! > ");
			s.nextLine();
		}
		
		// checks if the dealer got blackjack
		if (dealerHand.value == 21 || dealerHand.value == 22) {
			winner = -1;
			System.out.println("The dealer got Blackjack! \nPress Enter! > ");
			s.nextLine();
		}
		
		// player draws
		boolean drawing = true;
		while (winner == 0) {
			while (drawing && winner == 0) {
				System.out.print("Player drawing... \n");
				// checks if the player wants to stand or hit
				System.out.print("Input 0 for stand and 1 for hit. \n> ");
				int decision = s.nextInt();
				s.nextLine();
				
				if (decision == 0) {
					drawing = false;
					break;
				} else {
					// checks for bust (over 21)
					if (draw(playerHand, deck)) {
						winner = -1;
						drawing = false;
						System.out.println("You bust! \nPress Enter! > ");
						s.nextLine();
						break;
					}
				}
			}
			
			// dealer draws if the hand is worth less than 17
			while (dealerHand.value < 17 && winner == 0) {
				System.out.print("\nDealer drawing...");
				// checks for bust (over 21)
				if (draw(dealerHand, deck)) {
					winner = 1;
					System.out.println("The dealer busts! \nPress Enter! > ");
					s.nextLine();
					break;
				}
				System.out.print("Press Enter! > ");
				s.nextLine();
			}
			
			// checks for winner
			if (dealerHand.value > playerHand.value && winner == 0) {
				winner = -1;
			} else if (dealerHand.value == playerHand.value){
				winner = 2;
			} else if (playerHand.value > dealerHand.value && winner == 0) {
				winner = 1;
			}
		}
		
		System.out.println("\n------------\n" +dealerHand);
		System.out.println(playerHand);
		
		// displays winner
		switch(winner) {
			case -1: System.out.println("The dealer won!"); break;
			case 1: System.out.println("You won!"); break;
			case 2: System.out.println("You tied!"); break;
		}
		
		
		s.close();

	}
	
	/* 
	 * Draws one card from the deck to the specified hand, then returns if the hand is now over 21
	 * @param Hand hand			the hand to draw the card to
	 * @param Deck deck			the deck to draw the card from
	 * @return boolean			returns true if the hand busts, returns false if the hand does not bust
	 */
	public static boolean draw(Hand hand, Deck deck) {
		hand.add(deck.draw());
		System.out.println("\nCard drawn: " + hand.hand.getLast());
		
		System.out.println("\n" + hand);
		
		return hand.value > 21;
	}

}
