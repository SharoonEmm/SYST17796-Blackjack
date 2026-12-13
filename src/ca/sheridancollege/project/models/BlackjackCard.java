/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Card;

/**
 *
 * @author mahbo
 */
public class BlackjackCard extends Card{
    
    private Rank rank;
    private Suit suit;
    //Constructor
    public BlackjackCard(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }
    //getters
    public Rank getRank() {
        return this.rank;
    }

    public Suit getSuit() {
        return this.suit;
    }
    
    //get rank value
    public int getValue() {
        return rank.getValue();
    }
    @Override
    public String toString() {
        return this.getRank() + " of " + this.getSuit();
    }
    
}
