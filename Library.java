
import java.util.ArrayList;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public int nextId() { return nextId++; }

    public void add(LibraryItem item) { items.add(item); }

    public boolean remove(int id) {
        LibraryItem item = findById(id);
        return item != null && items.remove(item);
    }

    public void update(int id, String title, int year, String author, String genre) {
        LibraryItem item = findById(id);
        if (item == null) throw new IllegalArgumentException("Item not found.");
        item.setTitle(title);
        item.setYear(year);
        if (item instanceof Book) {
            ((Book) item).setAuthor(author);
            ((Book) item).setGenre(genre);
        }
    }

    public ArrayList<LibraryItem> getAll() { return new ArrayList<>(items); }

    public LibraryItem findById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> result = new ArrayList<>();
        String k = keyword == null ? "" : keyword.trim().toLowerCase();
        for (LibraryItem item : items) {
            boolean match = item.getTitle().toLowerCase().contains(k);
            if (!match && item instanceof Book) {
                match = ((Book) item).getAuthor().toLowerCase().contains(k);
            }
            if (match) result.add(item);
        }
        return result;
    }
}
