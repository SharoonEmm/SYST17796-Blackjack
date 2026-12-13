/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.project.models;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mahbo
 */
public class RankTest {
    
    public RankTest() {
    }
    // --- getValue() tests ---

    // Test 1: Good input
    @Test
    public void testGetValueGood() {
        Rank rank = Rank.SIX;
        int expected = 6;
        int actual = rank.getValue();
        assertEquals(expected, actual);
    }

    // Test 2: Bad input
    @Test
    public void testGetValueBad() {
        Rank rank = Rank.SIX;
        int expected = 99;
        int actual = rank.getValue();
        assertNotEquals(expected, actual);
    }

    // Test 3: Boundary input
    @Test
    public void testGetValueBoundary() {
        Rank rank = Rank.ACE;
        int expected = 11;
        int actual = rank.getValue();
        assertEquals(expected, actual);
    }

    // --- getLabel() tests ---

    // Test 1: Good input
    @Test
    public void testGetLabelGood() {
        Rank rank = Rank.SIX;
        String expected = "6";
        String actual = rank.getLabel();
        assertEquals(expected, actual);
    }

    // Test 2: Bad input
    @Test
    public void testGetLabelBad() {
        Rank rank = Rank.SIX;
        String expected = "King";
        String actual = rank.getLabel();
        assertNotEquals(expected, actual);
    }

    // Test 3: Boundary input
    @Test
    public void testGetLabelBoundary() {
        Rank rank = Rank.TWO;
        String expected = "2";
        String actual = rank.getLabel();
        assertEquals(expected, actual);
    }

    // --- isAce() tests ---

    // Test 1: Good input
    @Test
    public void testIsAceGood() {
        Rank rank = Rank.ACE;
        boolean expected = true;
        boolean actual = rank.isAce();
        assertEquals(expected, actual);
    }

    // Test 2: Bad input
    @Test
    public void testIsAceBad() {
        Rank rank = Rank.KING;
        boolean expected = true;
        boolean actual = rank.isAce();
        assertNotEquals(expected, actual);
    }

    // Test 3: Boundary input
    @Test
    public void testIsAceBoundary() {
        Rank rank = Rank.TWO;
        boolean expected = false;
        boolean actual = rank.isAce();
        assertEquals(expected, actual);
    }
}
