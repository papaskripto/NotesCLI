public class Main {

	public static void main (String [] args) throws Exception {

		Note note = new Note ("I am here.");
		Note note1 = new Note ("Where are you?");

		NotesApp notesApp = new NotesApp ();

		notesApp.addNote (note);
		notesApp.addNote (note1);

		notesApp.deleteNote (note);

		String filename = "try.txt";
		notesApp.WriteToFile (filename, notes);
	}
}
