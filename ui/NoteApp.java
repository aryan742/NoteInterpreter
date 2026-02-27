package ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import service.NoteManager;
import storage.FileHandler;
import model.Note;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

public class NoteApp extends Application {

    private NoteManager noteManager = new NoteManager();
    private ListView<Note> listView = new ListView<>();
    private ObservableList<Note> observableNotes;

    private Label statusLabel = new Label();

    @Override
    public void start(Stage stage) {

        noteManager.setNotes(FileHandler.loadNotes());
        observableNotes = FXCollections.observableArrayList(noteManager.getNotes());
        listView.setItems(observableNotes);

        listView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Note note, boolean empty) {
                super.updateItem(note, empty);
                if (empty || note == null) {
                    setText(null);
                } else {
                    setText(formatNote(note));
                }
            }
        });

        Label title = new Label("Note Interpreter");
        title.setStyle("-fx-text-fill: #6c5ce7; -fx-font-size: 24px; -fx-font-weight: bold;");

        TextField inputField = new TextField();
        inputField.setPromptText("Enter note content...");

        TextField searchField = new TextField();
        searchField.setPromptText("Search notes...");

        Button addBtn = new Button("Add");
        Button editBtn = new Button("Edit");
        Button deleteBtn = new Button("Delete Selected");
        Button clearSearchBtn = new Button("Clear Search");

        addBtn.setOnAction(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                noteManager.addNote(text);
                refreshData();
                inputField.clear();
                setStatus("Note added successfully.");
            }
        });

        editBtn.setOnAction(e -> {
            Note selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                String newText = inputField.getText().trim();
                if (!newText.isEmpty()) {
                    noteManager.updateNote(selected.getId(), newText);
                    refreshData();
                    inputField.clear();
                    setStatus("Note updated.");
                }
            } else {
                setStatus("Select a note to edit.");
            }
        });

        deleteBtn.setOnAction(e -> {
            Note selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                noteManager.deleteNote(selected.getId());
                refreshData();
                setStatus("Note deleted.");
            } else {
                setStatus("Select a note to delete.");
            }
        });

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.isEmpty()) {
                listView.setItems(observableNotes);
            } else {
                listView.setItems(FXCollections.observableArrayList(
                        observableNotes.stream()
                                .filter(note -> note.getContent().toLowerCase()
                                        .contains(newVal.toLowerCase()))
                                .collect(Collectors.toList())
                ));
            }
        });

        clearSearchBtn.setOnAction(e -> {
            searchField.clear();
            listView.setItems(observableNotes);
        });

        HBox topInput = new HBox(15, inputField, addBtn, editBtn);
        topInput.setAlignment(Pos.CENTER);

        HBox searchBox = new HBox(15, searchField, clearSearchBtn);
        searchBox.setAlignment(Pos.CENTER);

        HBox bottomButtons = new HBox(15, deleteBtn);
        bottomButtons.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, title, topInput, searchBox, listView, bottomButtons, statusLabel);
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-padding: 30;");

        Scene scene = new Scene(root, 750, 600);
        scene.getStylesheets().add(
                getClass().getResource("styles/style.css").toExternalForm()
        );

        stage.setTitle("Note Interpreter");
        stage.setScene(scene);
        stage.show();

        refreshData();
    }

    private void refreshData() {
        observableNotes.setAll(noteManager.getNotes());
        FileHandler.saveNotes(noteManager.getNotes());
    }

    private String formatNote(Note note) {
        try {
            LocalDateTime time = LocalDateTime.parse(note.getTimestamp());
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMM yyyy • hh:mm a");
            return note.getId() + "  |  " +
                    note.getContent() + "\n" +
                    formatter.format(time);
        } catch (Exception e) {
            return note.toString();
        }
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #6c5ce7; -fx-font-weight: bold;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
