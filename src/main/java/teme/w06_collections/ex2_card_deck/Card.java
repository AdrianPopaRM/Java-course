package teme.w06_collections.ex2_card_deck;

enum Suit {
    DIAMONDS,
    CLUBS,
    HEARTS,
    SPADES
}

class Card {
    private int number;
    private Suit suit;

    Card(int number, Suit suit) {
        if (number >= 2 && number <= 14) {
            this.number = number;
        }
        this.suit = suit;
    }

    public int getNumber() {
        return number;
    }

    public Suit getSuit() {
        return suit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return number == card.getNumber() &&
                suit == card.getSuit();
    }

    @Override
    public String toString() {
        return "{" + number + ", " + suit + "}";
    }
}
