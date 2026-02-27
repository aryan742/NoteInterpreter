import parser.CommandParser;
import service.NoteManager;
import storage.FileHandler;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        NoteManager noteManager = new NoteManager();

        // Load existing notes
        noteManager.setNotes(FileHandler.loadNotes());

        CommandParser parser = new CommandParser(noteManager);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Command Line Note Interpreter");
        System.out.println("Type 'help' to see commands.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                FileHandler.saveNotes(noteManager.getNotes());
                System.out.println("Notes saved.");
                break;
            }

            parser.parse(input);
        }

        scanner.close();
    }
}

