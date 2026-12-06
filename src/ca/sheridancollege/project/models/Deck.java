/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;
import java.util.ArrayList;

/**
 *
 * @author mahbo
 */
public class Deck extends GroupOfCards{
   //constructor to create a group of 52 unique cards that are shuffled
    public Deck() {
        super(52);
        this.createDeck();
        this.shuffle();
    }
    private ArrayList<Card> createDeck(){
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                this.getCards().add(new BlackjackCard(rank, suit));
            }
        }
        return this.getCards();
    }
    
    //Draw and return one BlackjackCard from the deck
    public BlackjackCard dealCard() {
        if(getCards().isEmpty()) {
            return null;
        }
        return (BlackjackCard)getCards().remove(0);
    }
    
}
