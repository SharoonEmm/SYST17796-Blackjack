/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Player;
import javax.swing.JOptionPane;

public class BlackjackPlayer extends Player {

    private static final double DEFAULT_BALANCE = 1000.00;

    private final Hand hand;
    private double balance;
    private double currentBet;
    private boolean standing;
    private Deck deck;

    public BlackjackPlayer(String name) {
        this(name, DEFAULT_BALANCE);
    }

    public BlackjackPlayer(String name, double startingBalance) {
        super(requireName(name));

        if (!Double.isFinite(startingBalance) || startingBalance < 0) {
            throw new IllegalArgumentException("Starting balance must be zero or greater.");
        }

        balance = startingBalance;
        hand = new Hand();
    }

    private static String requireName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be blank.");
        }
        return name.trim();
    }

    public Hand getHand() {
        return hand;
    }

    public double getBalance() {
        return balance;
    }

    public double getCurrentBet() {
        return currentBet;
    }

    public boolean isStanding() {
        return standing;
    }

    public void setDeck(Deck deck) {
        if (deck == null) {
            throw new IllegalArgumentException("Deck cannot be null.");
        }
        this.deck = deck;
    }

    public boolean placeBet(double amount) {
        if (!Double.isFinite(amount)
                || amount <= 0
                || amount > balance
                || currentBet > 0) {
            return false;
        }

        currentBet = amount;
        balance -= amount;
        return true;
    }

    public boolean promptForBet() {
        while (currentBet == 0) {
            String input = JOptionPane.showInputDialog(
                    null,
                    getName() + ", enter your bet.\nBalance: " + moneyText(balance),
                    "Place Bet",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (input == null) {
                return false;
            }

            try {
                double amount = Double.parseDouble(input.trim());

                if (placeBet(amount)) {
                    return true;
                }

                JOptionPane.showMessageDialog(
                        null,
                        "Enter a bet greater than zero and no more than your balance.",
                        "Invalid Bet",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(
                        null,
                        "Enter a valid number for your bet.",
                        "Invalid Bet",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        return true;
    }

    private String moneyText(double amount) {
        long cents = Math.round(amount * 100);
        return "$" + cents / 100 + "." + (cents % 100 < 10 ? "0" : "") + cents % 100;
    }

    public void winBet() {
        requireActiveBet();
        balance += currentBet * 2;
        currentBet = 0;
    }

    public void winBlackjack() {
        requireActiveBet();
        balance += currentBet * 2.5;
        currentBet = 0;
    }

    public void pushBet() {
        requireActiveBet();
        balance += currentBet;
        currentBet = 0;
    }

    public void loseBet() {
        requireActiveBet();
        currentBet = 0;
    }

    private void requireActiveBet() {
        if (currentBet <= 0) {
            throw new IllegalStateException("There is no active bet to settle.");
        }
    }

    public void hit() {
        if (deck == null) {
            throw new IllegalStateException("Set the active deck before playing.");
        }
        if (standing) {
            throw new IllegalStateException("A standing player cannot hit.");
        }

        BlackjackCard card = deck.dealCard();

        if (card == null) {
            throw new IllegalStateException("The deck has no cards left to deal.");
        }

        hand.addCard(card);

        if (hand.isBust()) {
            standing = true;
            JOptionPane.showMessageDialog(
                    null,
                    getName() + " drew " + card + " and busted with " + hand.getTotal() + ".",
                    "Bust",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public void stand() {
        standing = true;
    }

    public void prepareForNewRound() {
        if (currentBet > 0) {
            throw new IllegalStateException("Settle the current bet before starting a new round.");
        }

        hand.clear();
        standing = false;
    }

    @Override
    public void play() {
        if (deck == null) {
            throw new IllegalStateException("Set the active deck before starting the player's turn.");
        }
        if (currentBet == 0 && !promptForBet()) {
            standing = true;
            return;
        }
        if (hand.isNaturalBlackjack()) {
            standing = true;
            return;
        }

        while (!standing && !hand.isBust()) {
            Object[] options = {"Hit", "Stand"};

            int choice = JOptionPane.showOptionDialog(
                    null,
                    getName() + "'s hand: " + hand.getCards()
                            + "\nHand total: " + hand.getTotal(),
                    "Blackjack",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                hit();
            } else {
                stand();
            }
        }
    }
}