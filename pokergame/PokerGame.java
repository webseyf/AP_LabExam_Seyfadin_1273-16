import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;

public class PokerGame extends Application {
    private GameLogic gameLogic;
    private Label player1Label;
    private Label player2Label;
    private Label player1CardsLabel;
    private Label player2CardsLabel;
    private Label resultLabel;
    private Button dealButton;
    private Button restartButton;

    @Override
    public void start(Stage primaryStage) {
        gameLogic = new GameLogic();
        gameLogic.startNewGame();

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // Top - Title
        Label titleLabel = new Label("Simple Poker Game");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        BorderPane.setAlignment(titleLabel, Pos.CENTER);
        root.setTop(titleLabel);

        // Center - Card display area
        VBox centerBox = new VBox(30);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(20));

        // Player 1 area
        VBox player1Box = createPlayerArea("Player 1", 1);
        player1Label = (Label) player1Box.getChildren().get(0);
        player1CardsLabel = (Label) player1Box.getChildren().get(1);

        // Player 2 area
        VBox player2Box = createPlayerArea("Player 2", 2);
        player2Label = (Label) player2Box.getChildren().get(0);
        player2CardsLabel = (Label) player2Box.getChildren().get(1);

        centerBox.getChildren().addAll(player1Box, player2Box);
        root.setCenter(centerBox);

        // Bottom - Buttons and result
        VBox bottomBox = new VBox(15);
        bottomBox.setAlignment(Pos.CENTER);

        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER);

        dealButton = new Button("Deal");
        dealButton.setFont(Font.font("Arial", 16));
        dealButton.setPrefWidth(100);
        dealButton.setOnAction(e -> handleDeal());

        restartButton = new Button("Restart");
        restartButton.setFont(Font.font("Arial", 16));
        restartButton.setPrefWidth(100);
        restartButton.setOnAction(e -> handleRestart());

        buttonBox.getChildren().addAll(dealButton, restartButton);

        resultLabel = new Label("Click 'Deal' to start!");
        resultLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        resultLabel.setStyle("-fx-text-fill: #333;");

        bottomBox.getChildren().addAll(buttonBox, resultLabel);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 500, 400);
        primaryStage.setTitle("Poker Game");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private VBox createPlayerArea(String playerName, int playerNum) {
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-border-color: #ccc; -fx-border-width: 2; -fx-border-radius: 10; -fx-padding: 20; -fx-background-color: #f9f9f9; -fx-background-radius: 10;");
        box.setPrefWidth(300);

        Label nameLabel = new Label(playerName);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Label cardsLabel = new Label("No cards dealt");
        cardsLabel.setFont(Font.font("Courier New", 20));
        cardsLabel.setStyle("-fx-text-fill: #555;");

        box.getChildren().addAll(nameLabel, cardsLabel);
        return box;
    }

    private void handleDeal() {
        if (gameLogic.getPlayer1Cards().isEmpty()) {
            gameLogic.dealCards();
        } else {
            // Start new round within same game
            gameLogic.dealCards();
        }

        updateDisplay();
    }

    private void handleRestart() {
        gameLogic.startNewGame();
        player1CardsLabel.setText("No cards dealt");
        player2CardsLabel.setText("No cards dealt");
        resultLabel.setText("Click 'Deal' to start!");
        resultLabel.setStyle("-fx-text-fill: #333;");
    }

    private void updateDisplay() {
        List<Card> p1Cards = gameLogic.getPlayer1Cards();
        List<Card> p2Cards = gameLogic.getPlayer2Cards();

        player1CardsLabel.setText(formatCards(p1Cards));
        player2CardsLabel.setText(formatCards(p2Cards));

        String result = gameLogic.determineWinner();
        resultLabel.setText(result);

        // Color code the result
        if (result.contains("Player 1 Wins")) {
            resultLabel.setStyle("-fx-text-fill: #2196F3;");
        } else if (result.contains("Player 2 Wins")) {
            resultLabel.setStyle("-fx-text-fill: #4CAF50;");
        } else if (result.contains("Draw")) {
            resultLabel.setStyle("-fx-text-fill: #FF9800;");
        }
    }

    private String formatCards(List<Card> cards) {
        if (cards.isEmpty()) return "No cards dealt";
        return String.join(", ", cards.stream().map(Card::toString).toList());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
