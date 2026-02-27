package service;

import model.Note;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class NoteManager {

    private List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public void addNote(String content) {
        String timestamp = LocalDateTime.now().toString();
        Note note = new Note(nextId++, content, timestamp);
        notes.add(note);
        System.out.println("Note added successfully.");
    }

    public void listNotes() {
        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }

        for (Note note : notes) {
            System.out.println(note);
        }
    }

    public void updateNote(int id, String newContent) {
      for (Note note : notes) {
          if (note.getId() == id) {
              notes.set(notes.indexOf(note),
                  new Note(id, newContent, note.getTimestamp()));
              break;
        }
      }
    }
    public void deleteNote(int id) {
        notes.removeIf(note -> note.getId() == id);
        System.out.println("Note deleted (if ID existed).");
    }

    public void searchNotes(String keyword) {
        for (Note note : notes) {
            if (note.getContent().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(note);
            }
        }
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> loadedNotes) {
        this.notes = loadedNotes;
        if (!loadedNotes.isEmpty()) {
            nextId = loadedNotes.get(loadedNotes.size() - 1).getId() + 1;
        }
    }
}

