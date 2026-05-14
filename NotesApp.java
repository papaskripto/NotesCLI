import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.ArrayList;

public class NotesApp {

	private static final String fileName = "Notes.txt";

	private static ArrayList<String> notes = new ArrayList<>();

	public static void main (String [] args) {

		Scanner scanner = new Scanner (System.in);

		while (true) {
			System.out.println ("	Notes App in the terminal	");
			System.out.println ("1. Add note.");
			System.out.println ("2. Delete note.");
			System.out.println ("3. List notes.");
			System.out.println ("4. Leave now.");

			String choice = scanner.nextLine ();

			switch (choice) {

				case "1":
					System.out.print ("Enter note: ");
					String content = scanner.nextLine ();
					addNote (content);
					break;
				case "2":
					listNotes ();
					System.out.print ("Choose note number to delete: ");
					int index = Integer.valueOf (scanner.nextLine ());
					deleteNote (index - 1);
					break;
				case "3":
					listNotes ();
					break;
				case "4":
					System.out.println ("Bye!");
					scanner.close ();
					return;
				default:
					System.out.println ("Invalid command!");
			}
		}
	}

	public static void addNote (String content) {

		try {
			notes.add (content);

			FileWriter writer = new FileWriter (fileName, true);
			writer.write (content + "\n");
			writer.close ();

			System.out.println ("Noted added!");

		} catch (IOException error) {
			System.out.println ("File not saved ");
		}
	}

	// Remove the note from the list, then
	// Rewrite the entire file with remaining notes
	public static void deleteNote (int index) {
		try {
			if (index < 0 || index >= notes.size ()) {
				System.out.println ("Note doesn't exist!");
				return;
			}
			notes.remove (index);

			FileWriter writer = new FileWriter (fileName);

			for (String note : notes) {
				writer.write (note + "\n");
			}

			writer.close ();

			System.out.println ("Note deleted!");

		} catch (IOException e) {
			System.out.println ("Error deleting note!");
		}
	}

	// List notes
	public static void listNotes () {
		if (notes.isEmpty ()) {
			System.out.println ("No notes found!");
			return;
		}
		for (int i =0; i < notes.size (); i++) {
			System.out.println ((i + 1) + ". " + notes.get (i));
		}
	}
}
