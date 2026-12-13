package ca.sheridancollege.project.models;

import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;

public class Hand extends GroupOfCards {

    private static final int BLACKJACK_TOTAL = 21;
    private static final int ACE_ADJUSTMENT = 10;

    public Hand() {
        super(52);
    }

    public void addCard(BlackjackCard card) {
        if (card == null) {
            throw new IllegalArgumentException("A hand cannot contain a null card.");
        }
        getCards().add(card);
    }

    public void clear() {
        getCards().clear();
    }

    public int calculateTotal() {
        int total = 0;
        int aceCount = 0;

        for (Card card : getCards()) {
            if (!(card instanceof BlackjackCard)) {
                throw new IllegalStateException(
                        "Hand contains a card that is not a BlackjackCard.");
            }

            int value = ((BlackjackCard) card).getValue();
            if (value < 1 || value > 11) {
                throw new IllegalStateException(
                        "BlackjackCard.getValue() must return a value from 1 to 11.");
            }

            total += value;
            if (((BlackjackCard) card).getRank().isAce()) {
                aceCount++;
            }
        }

        while (total > BLACKJACK_TOTAL && aceCount > 0) {
            total -= ACE_ADJUSTMENT;
            aceCount--;
        }

        return total;
    }

    public int getTotal() {
        return calculateTotal();
    }

    public boolean isBust() {
        return calculateTotal() > BLACKJACK_TOTAL;
    }

    public boolean isNaturalBlackjack() {
        return getCards().size() == 2 && calculateTotal() == BLACKJACK_TOTAL;
    }

    public int getCardCount() {
        return getCards().size();
    }
}
