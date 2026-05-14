public class Note {

	private String content;

	public Note (String content) {
		this.content = content;
	}

	public String getContent () {
		return this.content;
	}

	@Override
	public String toString () {
		return content;
	}
}
