package storage;

import model.Note;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String FILE_PATH = "data/notes.txt";

    public static void saveNotes(List<Note> notes) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Note note : notes) {
                writer.write(note.getId() + "|" + note.getContent() + "|" + note.getTimestamp());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving notes.");
        }
    }

    public static List<Note> loadNotes() {
        List<Note> notes = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String content = parts[1];
                String timestamp = parts[2];

                notes.add(new Note(id, content, timestamp));
            }
        } catch (IOException e) {
            // File may not exist first time, ignore
        }

        return notes;
    }
}

