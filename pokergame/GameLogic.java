import java.util.ArrayList;
import java.util.List;

public class GameLogic {
    private Deck deck;
    private List<Card> player1Cards;
    private List<Card> player2Cards;

    public GameLogic() {
        deck = new Deck();
        player1Cards = new ArrayList<>();
        player2Cards = new ArrayList<>();
    }

    public void startNewGame() {
        deck.initializeDeck();
        deck.shuffle();
        player1Cards.clear();
        player2Cards.clear();
    }

    public void dealCards() {
        player1Cards.clear();
        player2Cards.clear();
        
        // Deal 2 cards to each player
        player1Cards.add(deck.dealCard());
        player1Cards.add(deck.dealCard());
        player2Cards.add(deck.dealCard());
        player2Cards.add(deck.dealCard());
    }

    public List<Card> getPlayer1Cards() {
        return new ArrayList<>(player1Cards);
    }

    public List<Card> getPlayer2Cards() {
        return new ArrayList<>(player2Cards);
    }

    public Card getHighestCard(List<Card> cards) {
        if (cards.isEmpty()) return null;
        
        Card highest = cards.get(0);
        for (Card card : cards) {
            if (card.getValue() > highest.getValue()) {
                highest = card;
            }
        }
        return highest;
    }

    public String determineWinner() {
        if (player1Cards.isEmpty() || player2Cards.isEmpty()) {
            return "Deal cards first!";
        }

        Card p1Highest = getHighestCard(player1Cards);
        Card p2Highest = getHighestCard(player2Cards);

        if (p1Highest.getValue() > p2Highest.getValue()) {
            return "Player 1 Wins! (" + p1Highest + " beats " + p2Highest + ")";
        } else if (p2Highest.getValue() > p1Highest.getValue()) {
            return "Player 2 Wins! (" + p2Highest + " beats " + p1Highest + ")";
        } else {
            return "It's a Draw! (Both have " + p1Highest + ")";
        }
    }
}
