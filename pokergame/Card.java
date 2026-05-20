public class Card {
    private final String suit;
    private final int value;

    public Card(String suit, int value) {
        this.suit = suit;
        this.value = value;
    }

    public String getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public String getValueSymbol() {
        return switch (value) {
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            case 14 -> "A";
            default -> String.valueOf(value);
        };
    }

    public String getSuitSymbol() {
        return switch (suit) {
            case "Hearts" -> "\u2665";
            case "Diamonds" -> "\u2666";
            case "Clubs" -> "\u2663";
            case "Spades" -> "\u2660";
            default -> suit;
        };
    }

    @Override
    public String toString() {
        return getValueSymbol() + getSuitSymbol();
    }
}
