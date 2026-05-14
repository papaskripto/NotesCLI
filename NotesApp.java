import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;
import java.io.PrintWriter;


public class NotesApp {

	ArrayList<Note> notes;

	public NotesApp () {
		this.notes = new ArrayList<>();
	}

	// Add note
	public void addNote (Note note) {
		notes.add (note);
	}
	// List notes
	public String listNotes (ArrayList<Note> notes) {
		for (Note note : notes) {
			System.out.println (note);
		}
	}
	// Delete note
	public void deleteNote (Note note) {
		notes.remove (note);
	}
	// Store notes in filename.ext
	public static void WriteToFile (String fileName, ArrayList<Note> notes) throws Exception {
		PrintWriter writer = new PrintWriter (fileName);
		writer.println (notes);
		writer.close ();
	}

	// Read the file
	public void readFile (String fileName) {
		try (Scanner scanner = new Scanner (Paths.get (fileName))) {
			while (scanner.hasNext ()) {
				String line = scanner.nextLine ();
				if (line.isEmpty ()) {
					continue;
				}
				System.out.println (line);
			}
		} catch (Exception error) {
			System.out.println (error);
		}
	}
}
