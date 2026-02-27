package parser;

import service.NoteManager;

public class CommandParser {

    private NoteManager noteManager;

    public CommandParser(NoteManager noteManager) {
        this.noteManager = noteManager;
    }

    public void parse(String input) {

        String[] parts = input.split(" ", 2);
        String command = parts[0].toLowerCase();

        switch (command) {

            case "add":
                if (parts.length > 1) {
                    noteManager.addNote(parts[1]);
                } else {
                    System.out.println("Usage: add <note_content>");
                }
                break;

            case "list":
                noteManager.listNotes();
                break;

            case "delete":
                if (parts.length > 1) {
                    try {
                        int id = Integer.parseInt(parts[1]);
                        noteManager.deleteNote(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                }
                break;

            case "search":
                if (parts.length > 1) {
                    noteManager.searchNotes(parts[1]);
                }
                break;

            case "help":
                printHelp();
                break;

            case "exit":
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Unknown command. Type 'help'.");
        }
    }

    private void printHelp() {
        System.out.println("""
Available Commands:
add <content>
list
delete <id>
search <keyword>
help
exit
""");
    }
}

