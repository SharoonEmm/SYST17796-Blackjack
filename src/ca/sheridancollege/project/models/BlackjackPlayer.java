
package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Player;
import java.util.Scanner;

/**
 * Represents the Blackjack player and manages
 * the player's hand, balance, bets and actions.
 */
public class BlackjackPlayer extends Player {

    private static final int DEFAULT_BALANCE = 100;

    private final Hand hand;
    private int balance;
    private int currentBet;
    private boolean standing;
    private Deck deck;
    private Scanner input;

    public BlackjackPlayer(String name) {
        this(name, DEFAULT_BALANCE);
    }

    public BlackjackPlayer(String name, int startingBalance) {
        super(requireName(name));

        if (startingBalance < 0) {
            throw new IllegalArgumentException(
                    "Starting balance cannot be negative.");
        }

        this.balance = startingBalance;
        this.hand = new Hand();
        this.currentBet = 0;
        this.standing = false;
    }

    private static String requireName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Player name cannot be blank.");
        }

        return name.trim();
    }

    public Hand getHand() {
        return hand;
    }

    public int getBalance() {
        return balance;
    }

    public int getCurrentBet() {
        return currentBet;
    }

    public boolean isStanding() {
        return standing;
    }

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    public void setInput(Scanner input) {
        this.input = input;
    }

    /**
     * Validates and stores the player's bet.
     */
    public boolean placeBet(int amount) {

        if (amount <= 0 || amount > balance || currentBet != 0) {
            return false;
        }

        currentBet = amount;
        return true;
    }

    /**
     * Prompts the player to enter a valid bet.
     */
    public boolean promptForBet() {

        if (balance <= 0) {
            System.out.println("Insufficient points.");
            return false;
        }

        while (currentBet == 0) {

            System.out.println("Balance: " + balance + " points");
            System.out.print("Enter your bet: ");

            if (!input.hasNextLine()) {
                return false;
            }

            try {
                int amount = Integer.parseInt(input.nextLine().trim());

                if (placeBet(amount)) {
                    return true;
                }

                System.out.println("Invalid bet amount.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }

        return true;
    }

    /**
     * Updates the balance after the round result.
     */
    public void updateBalance(int amount) {

        if (currentBet == 0) {
            return;
        }

        if (amount == currentBet ||
                amount == -currentBet || amount == 0) {

            balance = balance + amount;
            currentBet = 0;
        }
    }

    /**
     * Deals another card to the player.
     */
    public void hit() {

        if (deck != null && !standing &&
                !hand.isBust() && currentBet > 0) {

            BlackjackCard card = deck.dealCard();

            if (card != null) {

                hand.addCard(card);

                System.out.println("You drew: " + card);
                System.out.println("Hand total: " + hand.getTotal());

                if (hand.isBust()) {
                    standing = true;
                    System.out.println("You busted!");
                }
            }
        }
    }

    /**
     * Ends the player's turn.
     */
    public void stand() {
        standing = true;
    }

    /**
     * Resets the player's hand for the next round.
     */
    public void prepareForNewRound() {

        if (currentBet == 0) {
            hand.clear();
            standing = false;
        }
    }

    /**
     * Allows the player to choose Hit or Stand.
     */
    @Override
    public void play() {

        if (currentBet == 0 || deck == null || input == null) {
            return;
        }

        if (hand.isNaturalBlackjack()) {
            standing = true;
            return;
        }

        while (!standing && !hand.isBust()) {

            System.out.println("\nYour hand: " + hand.getCards());
            System.out.println("Hand total: " + hand.getTotal());

            System.out.println("1. Hit");
            System.out.println("2. Stand");
            System.out.print("Enter your choice: ");

            if (!input.hasNextLine()) {
                stand();
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                hit();

            } else if (choice.equals("2")) {
                stand();

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
