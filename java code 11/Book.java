import java.util.Vector;

public class Book {
	private int _bookId;
	private String _title;
	private String _author;
	private String _iSBN;
	private boolean _availability;
	private String _publication;
	public Vector<Member> _unnamed_Member_ = new Vector<Member>();

	public boolean checkAvailability() {
		throw new UnsupportedOperationException();
	}

	public void updateDetails() {
		throw new UnsupportedOperationException();
	}
}