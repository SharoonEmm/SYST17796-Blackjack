
package ca.sheridancollege.project.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests player balance, betting and round functionality.
 */
public class BlackjackPlayerTest {

    // Test the starting balance.
    @Test
    public void testStartingBalance() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        assertEquals(100, player.getBalance());
    }

    // Test a valid bet.
    @Test
    public void testValidBet() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        assertTrue(player.placeBet(20));
        assertEquals(20, player.getCurrentBet());
        assertEquals(100, player.getBalance());
    }

    // Test a zero bet.
    @Test
    public void testZeroBet() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        assertFalse(player.placeBet(0));
        assertEquals(100, player.getBalance());
    }

    // Test a negative bet.
    @Test
    public void testNegativeBet() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        assertFalse(player.placeBet(-10));
        assertEquals(100, player.getBalance());
    }

    // Test a bet exceeding the available balance.
    @Test
    public void testExcessiveBet() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        assertFalse(player.placeBet(101));
        assertEquals(100, player.getBalance());
    }

    // Test betting the entire balance.
    @Test
    public void testMaximumBet() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        assertTrue(player.placeBet(100));
        assertEquals(100, player.getCurrentBet());
    }

    // Test winning a round.
    @Test
    public void testWin() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        player.placeBet(20);
        player.updateBalance(20);

        assertEquals(120, player.getBalance());
        assertEquals(0, player.getCurrentBet());
    }

    // Test losing a round.
    @Test
    public void testLoss() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        player.placeBet(20);
        player.updateBalance(-20);

        assertEquals(80, player.getBalance());
        assertEquals(0, player.getCurrentBet());
    }

    // Test a push.
    @Test
    public void testPush() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        player.placeBet(20);
        player.updateBalance(0);

        assertEquals(100, player.getBalance());
        assertEquals(0, player.getCurrentBet());
    }

    // Test that the balance cannot be updated twice.
    @Test
    public void testDuplicateBalanceUpdate() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        player.placeBet(20);
        player.updateBalance(20);
        player.updateBalance(20);

        assertEquals(120, player.getBalance());
    }

    // Test that a player with no points cannot place a bet.
    @Test
    public void testInsufficientBalance() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        player.placeBet(100);
        player.updateBalance(-100);

        assertEquals(0, player.getBalance());
        assertFalse(player.placeBet(1));
    }

    // Test resetting the player's hand for another round.
    @Test
    public void testPrepareForNewRound() {

        BlackjackPlayer player = new BlackjackPlayer("Player");

        player.getHand().addCard(
                new BlackjackCard(Rank.TEN, Suit.HEARTS));

        player.stand();
        player.prepareForNewRound();

        assertEquals(0, player.getHand().getCardCount());
        assertFalse(player.isStanding());
        assertEquals(100, player.getBalance());
    }
}
