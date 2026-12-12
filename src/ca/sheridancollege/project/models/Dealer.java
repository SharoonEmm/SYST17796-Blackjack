package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Player;

public class Dealer extends Player {

    private final Hand hand;
    private Deck deck;

    public Dealer(String name) {
        super(name);
        this.hand = new Hand();
    }

    public Hand getHand() {
        return hand;
    }

    public void setDeck(Deck deck) {
        if (deck == null) {
            throw new IllegalArgumentException("Deck cannot be null.");
        }
        this.deck = deck;
    }

    public void play(Deck deck) {
        setDeck(deck);
        play();
    }

    @Override
    public void play() {
        if (deck == null) {
            throw new IllegalStateException(
                    "Set the active deck before starting the dealer's turn.");
        }

        while (hand.getTotal() <= 16) {
            BlackjackCard nextCard = deck.dealCard();
            if (nextCard == null) {
                throw new IllegalStateException("The deck has no cards left to deal.");
            }
            hand.addCard(nextCard);
        }
    }

    public void prepareForNewRound() {
        hand.clear();
    }
}
