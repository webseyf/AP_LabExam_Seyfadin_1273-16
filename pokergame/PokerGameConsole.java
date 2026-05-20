import java.util.List;
import java.util.Scanner;

public class PokerGameConsole {
    private GameLogic gameLogic;
    private Scanner scanner;

    public PokerGameConsole() {
        gameLogic = new GameLogic();
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=================================");
        System.out.println("     SIMPLE POKER GAME");
        System.out.println("=================================");
        System.out.println();

        gameLogic.startNewGame();
        showMenu();
    }

    private void showMenu() {
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Deal Cards");
            System.out.println("2. Restart Game");
            System.out.println("3. Exit");
            System.out.print("\nEnter choice (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleDeal();
                case "2" -> handleRestart();
                case "3" -> {
                    System.out.println("\nThanks for playing!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private void handleDeal() {
        System.out.println("\n--- DEALING CARDS ---");
        gameLogic.dealCards();
        updateDisplay();
    }

    private void handleRestart() {
        System.out.println("\n--- RESTARTING GAME ---");
        gameLogic.startNewGame();
        System.out.println("New game started! Deck reshuffled.");
    }

    private void updateDisplay() {
        List<Card> p1Cards = gameLogic.getPlayer1Cards();
        List<Card> p2Cards = gameLogic.getPlayer2Cards();

        System.out.println();
        System.out.println("+----------------------------------------+");
        System.out.println("|              PLAYER HANDS              |");
        System.out.println("+----------------------------------------+");
        System.out.println("| Player 1: " + formatCards(p1Cards));
        System.out.println("| Player 2: " + formatCards(p2Cards));
        System.out.println("+----------------------------------------+");
        System.out.println();

        String result = gameLogic.determineWinner();
        System.out.println("  >>> " + result + " <<<");
        System.out.println();
    }

    private String formatCards(List<Card> cards) {
        if (cards.isEmpty()) return "No cards dealt";
        return String.join(", ", cards.stream().map(Card::toString).toList());
    }

    public static void main(String[] args) {
        new PokerGameConsole().start();
    }
}
