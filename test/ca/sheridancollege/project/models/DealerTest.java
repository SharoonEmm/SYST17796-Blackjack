
package ca.sheridancollege.project.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the automatic behaviour of the dealer.
 */
public class DealerTest {

    // Test dealer drawing on a total of 16.
    @Test
    public void testDealerHitsOnSixteen() {

        Dealer dealer = new Dealer("Dealer");
        Deck deck = new Deck();

        dealer.getHand().addCard(
                new BlackjackCard(Rank.TEN, Suit.HEARTS));
        dealer.getHand().addCard(
                new BlackjackCard(Rank.SIX, Suit.SPADES));

        dealer.setDeck(deck);
        dealer.play();

        assertTrue(dealer.getHand().getCardCount() > 2);
        assertTrue(dealer.getHand().getTotal() >= 17);
    }

    // Test dealer standing on a total of 17.
    @Test
    public void testDealerStandsOnSeventeen() {

        Dealer dealer = new Dealer("Dealer");
        Deck deck = new Deck();

        dealer.getHand().addCard(
                new BlackjackCard(Rank.TEN, Suit.HEARTS));
        dealer.getHand().addCard(
                new BlackjackCard(Rank.SEVEN, Suit.SPADES));

        dealer.setDeck(deck);
        dealer.play();

        assertEquals(17, dealer.getHand().getTotal());
        assertEquals(2, dealer.getHand().getCardCount());
    }

    // Test dealer standing on a total of 20.
    @Test
    public void testDealerStandsOnTwenty() {

        Dealer dealer = new Dealer("Dealer");
        Deck deck = new Deck();

        dealer.getHand().addCard(
                new BlackjackCard(Rank.KING, Suit.HEARTS));
        dealer.getHand().addCard(
                new BlackjackCard(Rank.QUEEN, Suit.SPADES));

        dealer.setDeck(deck);
        dealer.play();

        assertEquals(20, dealer.getHand().getTotal());
        assertEquals(2, dealer.getHand().getCardCount());
    }

    // Test dealer standing on soft 17.
    @Test
    public void testDealerStandsOnSoftSeventeen() {

        Dealer dealer = new Dealer("Dealer");
        Deck deck = new Deck();

        dealer.getHand().addCard(
                new BlackjackCard(Rank.ACE, Suit.HEARTS));
        dealer.getHand().addCard(
                new BlackjackCard(Rank.SIX, Suit.SPADES));

        dealer.setDeck(deck);
        dealer.play();

        assertEquals(17, dealer.getHand().getTotal());
        assertEquals(2, dealer.getHand().getCardCount());
    }

    // Test dealer hand reset.
    @Test
    public void testPrepareForNewRound() {

        Dealer dealer = new Dealer("Dealer");

        dealer.getHand().addCard(
                new BlackjackCard(Rank.TEN, Suit.HEARTS));

        dealer.prepareForNewRound();

        assertEquals(0, dealer.getHand().getCardCount());
        assertEquals(0, dealer.getHand().getTotal());
    }
}
