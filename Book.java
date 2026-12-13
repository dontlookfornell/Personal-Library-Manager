
public class Book extends LibraryItem implements Borrowable {
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrower;

    public Book(int id, String title, String author, int year, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.borrower = "";
    }

    public String getAuthor() { return author; }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getGenre() { return genre; }

    public void setGenre(String genre) {
        this.genre = (genre == null || genre.trim().isEmpty()) ? "Other" : genre.trim();
    }

    public String getBorrower() { return borrower; }

    @Override
    public void borrow(String name) {
        if (borrowed) throw new IllegalStateException("Already borrowed by " + borrower + ".");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Borrower name cannot be empty.");
        borrowed = true;
        borrower = name.trim();
    }

    @Override
    public void returnItem() {
        if (!borrowed) throw new IllegalStateException("This item is not borrowed.");
        borrowed = false;
        borrower = "";
    }

    @Override
    public boolean isBorrowed() { return borrowed; }

    @Override
    public String getDetails() {
        return "Book: " + getTitle() + " by " + author + "\nYear: " + getYear() + "\nGenre: " + genre
                + "\nStatus: " + (borrowed ? "\nBorrowed by :" + borrower : "Available");
    }

    @Override
    public String toString() {
        return super.toString() + " - " + author + " [" + genre + "] " + (borrowed ? "Borrowed" : "Available");
    }
}
