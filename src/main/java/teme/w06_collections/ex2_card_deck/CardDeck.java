package teme.w06_collections.ex2_card_deck;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

class CardDeck {
    private List<Card> fullSetOfCards = new LinkedList<>();
    private int cardCount;
    private int removedCards;

    CardDeck() {
        createDeck();
    }

    void shuffle() {
        createDeck();
        Collections.shuffle(fullSetOfCards);
    }

    List<Card> dealHand(int handSize) {
        List<Card> dealtCards = new LinkedList<>();

        if (fullSetOfCards.size() <= handSize) {
            List<Card> leftCards = new LinkedList<>(fullSetOfCards);
            cardCount = 0;
            removedCards += fullSetOfCards.size();
            fullSetOfCards.clear();
            return leftCards;
        }

        if (handSize > 0) {

            for (int i = handSize; i > 0; i--) {
                dealtCards.add(fullSetOfCards.get(i));
                fullSetOfCards.remove(i);
                cardCount--;
                removedCards++;
            }
        }
        return dealtCards;
    }

    int getAvailableCardCount() {

        return cardCount;
    }

    int getUsedCardCount() {

        return removedCards;
    }

    @Override
    public String toString() {
        return "CardDeck{" + fullSetOfCards + '}';
    }

    private void createDeck() {
        fullSetOfCards.clear();
        for (Suit suit : Suit.values()) {
            for (int i = 2; i <= 14; i++) {
                fullSetOfCards.add(new Card(i, suit));
            }
        }
        cardCount = fullSetOfCards.size();
        removedCards = 0;
    }

    /**
     * Just for some manual tests
     */
    public static void main(String[] args) {
        CardDeck deck = new CardDeck();
        //System.out.println(deck);
        System.out.println(deck.dealHand(5)); // <- print 5 cards 3 times
        System.out.println(deck.dealHand(5));
        System.out.println(deck.dealHand(5));
        System.out.println(deck.dealHand(50)); // <- only 39 cards should be printed here
        System.out.println(deck.dealHand(50)); // <- and empty list should be printed
        deck.shuffle();
        //System.out.println(deck);
        System.out.println(deck.dealHand(5)); // <- another 5 cards
    }
}
