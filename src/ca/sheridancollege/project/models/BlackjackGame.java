
package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Game;
import java.util.Scanner;

/**
 * Controls the Blackjack game, rounds and results.
 */
public class BlackjackGame extends Game {

    private Deck deck;
    private BlackjackPlayer player;
    private Dealer dealer;
    private Scanner input;

    public BlackjackGame(String name) {
        super(name);
        input = new Scanner(System.in);
    }

    /**
     * Registers the player before starting the game.
     */
    private boolean registerPlayer() {

        String name = "";

        while (name.isEmpty()) {

            System.out.print("Enter your name: ");

            if (!input.hasNextLine()) {
                return false;
            }

            name = input.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be blank.");
            }
        }

        player = new BlackjackPlayer(name);
        dealer = new Dealer("Dealer");

        player.setInput(input);

        getPlayers().add(player);
        getPlayers().add(dealer);

        System.out.println("\nWelcome, " + player.getName() + "!");
        System.out.println("Starting balance: "
                + player.getBalance() + " points");

        return true;
    }

    /**
     * Controls the game session.
     */
    @Override
    public void play() {

        System.out.println("========================");
        System.out.println("       BLACKJACK");
        System.out.println("========================");

        if (!registerPlayer()) {
            return;
        }

        boolean playing = true;
        boolean firstRound = true;

        while (playing) {

            if (player.getBalance() <= 0) {
                System.out.println("Insufficient points. Game over.");
                break;
            }

            System.out.println("\n----- MAIN MENU -----");

            if (firstRound) {
                System.out.println("1. Start Game");
            } else {
                System.out.println("1. Play Again");
            }

            System.out.println("2. View Balance");
            System.out.println("3. Exit Game");
            System.out.print("Enter your choice: ");

            if (!input.hasNextLine()) {
                break;
            }

            String choice = input.nextLine().trim();

            switch (choice) {

                case "1":

                    if (playRound()) {
                        firstRound = false;
                    } else {
                        playing = false;
                    }

                    break;

                case "2":
                    System.out.println("Current balance: "
                            + player.getBalance() + " points");
                    break;

                case "3":
                    playing = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        System.out.println("\nFinal balance: "
                + player.getBalance() + " points");

        System.out.println("Thank you for playing Blackjack!");
    }

    /**
     * Prepares and plays one round of Blackjack.
     */
    private boolean playRound() {

        player.prepareForNewRound();
        dealer.prepareForNewRound();

        deck = new Deck();

        player.setDeck(deck);
        dealer.setDeck(deck);

        if (!player.promptForBet()) {
            return false;
        }

        dealInitialCards();

        System.out.println("\n----- NEW ROUND -----");

        System.out.println("Your hand: "
                + player.getHand().getCards());

        System.out.println("Your total: "
                + player.getHand().getTotal());

        System.out.println("Dealer's hand: "
                + dealer.getHand().getCards().get(0)
                + ", [Hidden Card]");

        // Resolve natural Blackjack before normal turns.
        if (player.getHand().isNaturalBlackjack()
                || dealer.getHand().isNaturalBlackjack()) {

            declareWinner();
            return true;
        }

        // Player's turn.
        player.play();

        // Dealer only plays if the player has not busted.
        if (!player.getHand().isBust()) {

            System.out.println("\n----- DEALER TURN -----");

            System.out.println("Dealer's hand: "
                    + dealer.getHand().getCards());

            System.out.println("Dealer's total: "
                    + dealer.getHand().getTotal());

            dealer.play();
        }

        declareWinner();

        return true;
    }

    /**
     * Deals two cards to each participant.
     */
    private void dealInitialCards() {

        for (int i = 0; i < 2; i++) {

            player.getHand().addCard(deck.dealCard());
            dealer.getHand().addCard(deck.dealCard());
        }
    }

    /**
     * Determines the result and updates the player's balance.
     */
    @Override
    public void declareWinner() {

        Hand playerHand = player.getHand();
        Hand dealerHand = dealer.getHand();

        int playerTotal = playerHand.getTotal();
        int dealerTotal = dealerHand.getTotal();

        int bet = player.getCurrentBet();
        int balanceChange = 0;

        String result;

        if (playerHand.isBust()) {

            result = "Player busts. Dealer wins!";
            balanceChange = -bet;

        } else if (playerHand.isNaturalBlackjack()
                && dealerHand.isNaturalBlackjack()) {

            result = "Both have Blackjack. Push!";

        } else if (playerHand.isNaturalBlackjack()) {

            result = "Blackjack! You win!";
            balanceChange = bet;

        } else if (dealerHand.isNaturalBlackjack()) {

            result = "Dealer has Blackjack. You lose!";
            balanceChange = -bet;

        } else if (dealerHand.isBust()) {

            result = "Dealer busts. You win!";
            balanceChange = bet;

        } else if (playerTotal > dealerTotal) {

            result = "You win!";
            balanceChange = bet;

        } else if (playerTotal < dealerTotal) {

            result = "Dealer wins!";
            balanceChange = -bet;

        } else {

            result = "Push! The round is a tie.";
        }

        player.updateBalance(balanceChange);

        System.out.println("\n----- ROUND RESULT -----");

        System.out.println("Your hand: "
                + playerHand.getCards());

        System.out.println("Your total: " + playerTotal);

        System.out.println("Dealer's hand: "
                + dealerHand.getCards());

        System.out.println("Dealer's total: " + dealerTotal);

        System.out.println(result);

        System.out.println("Current balance: "
                + player.getBalance() + " points");
    }

    /**
     * Starts the Blackjack application.
     */
    public static void main(String[] args) {

        BlackjackGame game = new BlackjackGame("Blackjack");

        game.play();
    }
}
