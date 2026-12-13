
public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed;
    private String borrower;

    public Magazine(int id, String title, int year, int issueNumber) {
        super(id, title, year);
        setIssueNumber(issueNumber);
        this.borrowed = false;
        this.borrower = "";
    }

    public int getIssueNumber(){ 
        return issueNumber;
        
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber < 1) throw new IllegalArgumentException("Issue number must be 1 or more.");
        this.issueNumber = issueNumber;
    }

    public String getBorrower(){ 
        return borrower;
        
    }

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
        return "Magazine: " + getTitle() + "\nYear: " + getYear() + "\nIssue #" + issueNumber
                + "\nStatus: " + (borrowed ? "\nBorrowed by " + borrower : "Available");
    }

    @Override
    public String toString() {
        return super.toString() + " - Issue " + issueNumber + " " + (borrowed ? "Borrowed" : "Available");
    }
}
