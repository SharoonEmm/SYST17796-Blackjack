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
public class SuitTest {
    
    public SuitTest() {
    }
    
    
    // Test 1: Good input
    @Test
    public void testValueOfGood() {
        Suit expected = Suit.CLUBS;
        Suit actual = Suit.valueOf("CLUBS");
        assertEquals(expected, actual);
    }

    // Test 2: Bad input
    @Test
    public void testValueOfBad() {
        Suit expected = Suit.CLUBS;
        Suit actual = Suit.valueOf("HEARTS");
        assertNotEquals(expected, actual);
      }

    // Test 3: Boundary input
    @Test
    public void testValueOfBoundary() {
        assertEquals(Suit.CLUBS, Suit.valueOf("CLUBS"));   // First element (index 0)
        assertEquals(Suit.HEARTS, Suit.valueOf("HEARTS")); // Last element (index 3)
    }
     // Test 1: Good input (verifies total number of suits is 4)
    @Test
    public void testValuesCountGood() {
        int expected = 4;
        int actual = Suit.values().length;
        assertEquals(expected, actual);
    }

    // Test 2: Bad input
    @Test
    public void testValuesCountBad() {
        int unexpected = 5;
        int actual = Suit.values().length;
        assertNotEquals(unexpected, actual);
    }

    // Test 3: Boundary input
    @Test
    public void testValuesBoundary() {
        Suit[] suits = Suit.values();
        assertEquals(Suit.CLUBS, suits[0]);
        assertEquals(Suit.SPADES, suits[suits.length - 1]);
    }
}
