

public abstract class LibraryItem {
    private int id;
    private String title;
    private int year;

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        setTitle(title);
        setYear(year);
    }

    public abstract String getDetails();

    public int getId() { return id; }

    public String getTitle() { return title; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public int getYear() { return year; }

    public void setYear(int year) {
        if (year < 1960 || year > 2026) {
            throw new IllegalArgumentException("Year must be between 1960 and 2026");
        }
        this.year = year;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " (" + year + ")";
    }
}
