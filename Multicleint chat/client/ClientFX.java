import java.io.*;
import java.net.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ClientFX extends Application {

    private Socket socket;
    private DataInputStream dis;
    private DataOutputStream dos;
    private String name;
    private ListView<String> messageList;
    private TextField inputField;
    private Button sendButton;
    private Button fileButton;

    @Override
    public void start(Stage primaryStage) {
        // Username dialog
        TextInputDialog nameDialog = new TextInputDialog();
        nameDialog.setTitle("Chat Login");
        nameDialog.setHeaderText("Enter your username");
        nameDialog.setContentText("Username:");
        nameDialog.showAndWait().ifPresent(n -> name = n);

        if (name == null || name.isEmpty()) {
            Platform.exit();
            return;
        }

        // Setup UI
        messageList = new ListView<>();
        messageList.setPrefHeight(400);

        inputField = new TextField();
        inputField.setPromptText("Type a message...");
        inputField.setDisable(true);
        inputField.setOnAction(e -> sendMessage());

        sendButton = new Button("Send");
        sendButton.setDisable(true);
        sendButton.setOnAction(e -> sendMessage());

        fileButton = new Button("Send File");
        fileButton.setDisable(true);
        fileButton.setOnAction(e -> sendFile());

        HBox inputBox = new HBox(10, inputField, sendButton, fileButton);
        inputBox.setPadding(new Insets(10));
        HBox.setHgrow(inputField, Priority.ALWAYS);

        VBox root = new VBox(10, messageList, inputBox);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 500, 500);
        primaryStage.setTitle("Chat Client - " + name);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Connect to server
        connectToServer();
    }

    private void connectToServer() {
        new Thread(() -> {
            try {
                socket = new Socket("localhost", 1234);
                dis = new DataInputStream(socket.getInputStream());
                dos = new DataOutputStream(socket.getOutputStream());

                // Send name
                dos.writeUTF(name);
                dos.flush();

                Platform.runLater(() -> {
                    inputField.setDisable(false);
                    sendButton.setDisable(false);
                    fileButton.setDisable(false);
                    inputField.requestFocus();
                });

                // Receive messages
                String msg;
                while ((msg = dis.readUTF()) != null) {
                    String finalMsg = msg;
                    Platform.runLater(() -> messageList.getItems().add(finalMsg));
                }
            } catch (Exception e) {
                Platform.runLater(() -> {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Could not connect to server: " + e.getMessage());
                    alert.show();
                });
            }
        }).start();
    }

    private void sendMessage() {
        String msg = inputField.getText().trim();
        if (!msg.isEmpty()) {
            try {
                dos.writeUTF("MSG");
                dos.writeUTF(msg);
                dos.flush();
                inputField.clear();
            } catch (IOException e) {
                showError("Failed to send message: " + e.getMessage());
            }
        }
    }

    private void sendFile() {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(null);
        
        if (file != null && file.exists()) {
            new Thread(() -> {
                try {
                    dos.writeUTF("FILE");
                    dos.writeUTF(file.getName());
                    dos.writeLong(file.length());

                    FileInputStream fis = new FileInputStream(file);
                    byte[] buffer = new byte[4096];
                    int bytes;

                    while ((bytes = fis.read(buffer)) > 0) {
                        dos.write(buffer, 0, bytes);
                    }

                    fis.close();
                    dos.flush();
                    Platform.runLater(() -> messageList.getItems().add("File sent: " + file.getName()));
                } catch (Exception e) {
                    showError("Failed to send file: " + e.getMessage());
                }
            }).start();
        }
    }

    private void showError(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR, message);
            alert.show();
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
