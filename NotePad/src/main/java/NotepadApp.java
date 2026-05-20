import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class NotepadApp extends Application {

    private TextArea textArea;
    private Stage primaryStage;
    private File currentFile;
    private Label statusLabel;
    private boolean hasUnsavedChanges = false;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("Notepad");

        textArea = new TextArea();
        textArea.setWrapText(true);

        MenuBar menuBar = createMenuBar();

        statusLabel = new Label("Words: 0 | Characters: 0");
        statusLabel.setStyle("-fx-padding: 5px; -fx-background-color: #f0f0f0;");

        textArea.textProperty().addListener((observable, oldValue, newValue) -> {
            updateWordCount();
            hasUnsavedChanges = true;
        });

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(textArea);
        root.setBottom(statusLabel);

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(event -> {
            if (!confirmClose()) {
                event.consume();
            }
        });
        primaryStage.show();
    }

    private MenuBar createMenuBar() {
        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");

        MenuItem openItem = new MenuItem("Open");
        MenuItem saveItem = new MenuItem("Save");
        MenuItem exitItem = new MenuItem("Exit");

        MenuItem copyItem = new MenuItem("Copy");
        MenuItem pasteItem = new MenuItem("Paste");
        MenuItem cutItem = new MenuItem("Cut");
        MenuItem selectAllItem = new MenuItem("Select All");

        openItem.setOnAction(e -> openFile());
        saveItem.setOnAction(e -> saveFile());
        exitItem.setOnAction(e -> {
            if (confirmClose()) {
                primaryStage.close();
            }
        });

        copyItem.setOnAction(e -> textArea.copy());
        pasteItem.setOnAction(e -> textArea.paste());
        cutItem.setOnAction(e -> textArea.cut());
        selectAllItem.setOnAction(e -> textArea.selectAll());

        fileMenu.getItems().addAll(openItem, saveItem, new SeparatorMenuItem(), exitItem);
        editMenu.getItems().addAll(copyItem, pasteItem, cutItem, new SeparatorMenuItem(), selectAllItem);

        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(fileMenu, editMenu);

        return menuBar;
    }

    private void openFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Text File");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        File file = fileChooser.showOpenDialog(primaryStage);
        if (file != null) {
            currentFile = file;
            readFile(file);
        }
    }

    private void saveFile() {
        if (currentFile == null) {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Text File");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Text Files", "*.txt")
            );

            File file = fileChooser.showSaveDialog(primaryStage);
            if (file != null) {
                currentFile = file;
                writeFile(file);
            }
        } else {
            writeFile(currentFile);
        }
    }

    private void readFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
            textArea.setText(content.toString());
            primaryStage.setTitle("Notepad - " + file.getName());
            hasUnsavedChanges = false;
            updateWordCount();
        } catch (IOException e) {
            showAlert("Error opening file: " + e.getMessage());
        }
    }

    private void writeFile(File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8))) {
            writer.write(textArea.getText());
            primaryStage.setTitle("Notepad - " + file.getName());
            hasUnsavedChanges = false;
            updateWordCount();
        } catch (IOException e) {
            showAlert("Error saving file: " + e.getMessage());
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean confirmClose() {
        if (!hasUnsavedChanges) {
            return true;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Exit");
        alert.setHeaderText(null);
        alert.setContentText("Do you want to exit without saving?");

        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private void updateWordCount() {
        String text = textArea.getText();
        int charCount = text.length();
        String[] words = text.trim().isEmpty() ? new String[0] : text.trim().split("\\s+");
        int wordCount = words.length;

        statusLabel.setText("Words: " + wordCount + " | Characters: " + charCount);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
