/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.project.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mahbo
 */
public class BlackjackCardTest {
    
    public BlackjackCardTest() {
    }
    
   // --- getValue() tests ---

    // Test 1: Good input
    @Test
    public void testGetValueGood() {
        BlackjackCard card = new BlackjackCard(Rank.SEVEN, Suit.HEARTS);
        int expected = 7;
        int actual = card.getValue();
        assertEquals(expected, actual);
    }

    // Test 2: Bad input
    @Test
    public void testGetValueBad() {
        BlackjackCard card = new BlackjackCard(Rank.KING, Suit.SPADES);
        int expected = 1;
        int actual = card.getValue();
        assertNotEquals(expected, actual);
    }

    // Test 3: Boundary input
    @Test
    public void testGetValueBoundary() {
        BlackjackCard card = new BlackjackCard(Rank.ACE, Suit.CLUBS);
        int expected = 11;
        int actual = card.getValue();
        assertEquals(expected, actual);
    }

    // --- toString() test ---

    @Test
    public void testToString() {
        BlackjackCard card = new BlackjackCard(Rank.KING, Suit.CLUBS);
        String expected = "KING of CLUBS";
        String actual = card.toString();
        assertEquals(expected, actual);
    }
}
