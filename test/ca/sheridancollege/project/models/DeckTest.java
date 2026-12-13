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
public class DeckTest {
    
    public DeckTest() {
    }
    
    // Test 1: Good input (first deal returns a card and shrinks the deck from 52 to 51)
    @Test
    public void testDealCardGood() {
        Deck deck = new Deck();
        BlackjackCard dealt = deck.dealCard();
        boolean actual = (dealt != null) && (deck.getCards().size() == 51);
        boolean expected = true;
        assertEquals(expected, actual);
    }

    // Test 2: Bad input (dealing all 52 cards then calling dealCard() again returns null)
    @Test
    public void testDealCardBadEmptyDeck() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }
        BlackjackCard actual = deck.dealCard();
        BlackjackCard expected = null;
        assertEquals(expected, actual);
    }

    // Test 3: Boundary input (dealing all 52 cards yields 52 unique cards with no duplicates)
    @Test
    public void testDealCardBoundaryAll52Unique() {
        Deck deck = new Deck();
        java.util.HashSet<String> uniqueCards = new java.util.HashSet<>();
        for (int i = 0; i < 52; i++) {
            BlackjackCard card = deck.dealCard();
            if (card != null) {
                uniqueCards.add(card.getRank() + "-" + card.getSuit());
            }
        }
        int expected = 52;
        int actual = uniqueCards.size();
        assertEquals(expected, actual);
    }
    
}
