
package ca.sheridancollege.project.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Blackjack hand calculations.
 */
public class HandTest {

    // Test normal hand calculation.
    @Test
    public void testHandTotal() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.FIVE, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.TEN, Suit.SPADES));

        assertEquals(15, hand.getTotal());
    }

    // Test Ace counted as 11.
    @Test
    public void testAceValueEleven() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.ACE, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.SEVEN, Suit.SPADES));

        assertEquals(18, hand.getTotal());
    }

    // Test Ace counted as 1.
    @Test
    public void testAceValueOne() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.ACE, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.TEN, Suit.SPADES));
        hand.addCard(new BlackjackCard(Rank.FIVE, Suit.CLUBS));

        assertEquals(16, hand.getTotal());
    }

    // Test multiple Aces.
    @Test
    public void testMultipleAces() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.ACE, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.ACE, Suit.SPADES));
        hand.addCard(new BlackjackCard(Rank.NINE, Suit.CLUBS));

        assertEquals(21, hand.getTotal());
    }

    // Test a hand exceeding 21.
    @Test
    public void testBust() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.KING, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.QUEEN, Suit.SPADES));
        hand.addCard(new BlackjackCard(Rank.FIVE, Suit.CLUBS));

        assertTrue(hand.isBust());
    }

    // Test natural Blackjack.
    @Test
    public void testNaturalBlackjack() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.ACE, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.KING, Suit.SPADES));

        assertTrue(hand.isNaturalBlackjack());
    }

    // Test that three cards totaling 21 are not natural Blackjack.
    @Test
    public void testNotNaturalBlackjack() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.SIX, Suit.HEARTS));
        hand.addCard(new BlackjackCard(Rank.FIVE, Suit.SPADES));
        hand.addCard(new BlackjackCard(Rank.TEN, Suit.CLUBS));

        assertFalse(hand.isNaturalBlackjack());
        assertEquals(21, hand.getTotal());
    }

    // Test clearing the hand.
    @Test
    public void testClearHand() {

        Hand hand = new Hand();

        hand.addCard(new BlackjackCard(Rank.TEN, Suit.HEARTS));

        hand.clear();

        assertEquals(0, hand.getTotal());
        assertEquals(0, hand.getCardCount());
    }
}
