import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        
        
            System.out.println("=== Nell's Library Manager===");
        while (running) {
            System.out.println("\n-  Catalogs:");
            System.out.println("1. List all items");
            System.out.println("2. Add book");
            System.out.println("3. Add magazine");
            System.out.println("4. Search by title or author");
            System.out.println("5. Borrow a book/magazine");
            System.out.println("6. Return a book/magazine");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1":
                        printItems(library.getAll());
                        break;
                    case "2":
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Year: ");
                        int year = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Genre: ");
                        String genre = sc.nextLine();
                        library.add(new Book(library.nextId(), title, author, year, genre));
                        System.out.println("Book added.");
                        break;
                    case "3":
                        System.out.print("Title: ");
                        String mTitle = sc.nextLine();
                        System.out.print("Year: ");
                        int mYear = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Issue number: ");
                        int issue = Integer.parseInt(sc.nextLine().trim());
                        library.add(new Magazine(library.nextId(), mTitle, mYear, issue));
                        System.out.println("Magazine added.");
                        break;
                    case "4":
                        System.out.print("Keyword: ");
                        printItems(library.search(sc.nextLine()));
                        break;
                    case "5":
                        System.out.print("Item ID: ");
                        LibraryItem toBorrow = library.findById(Integer.parseInt(sc.nextLine().trim()));
                        if (toBorrow instanceof Borrowable) {
                            System.out.print("Borrower name: ");
                            ((Borrowable) toBorrow).borrow(sc.nextLine());
                            System.out.println("Item borrowed.");
                        } else {
                            System.out.println("Item not found.");
                        }
                        break;
                    case "6":
                        System.out.print("Item ID: ");
                        LibraryItem toReturn = library.findById(Integer.parseInt(sc.nextLine().trim()));
                        if (toReturn instanceof Borrowable) {
                            ((Borrowable) toReturn).returnItem();
                            System.out.println("Item returned.");
                        } else {
                            System.out.println("Item not found.");
                        }
                        break;
                    case "7":
                        running = false;
                        System.out.println("Thank you for using our service! See ya again!");
                        break;
                    default:
                        System.out.println("Invalid choice. Enter 1-7.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a whole number.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printItems(List<LibraryItem> items) {
        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }
        for (LibraryItem item : items) {
            System.out.println(item.getDetails() + "  (ID " + item.getId() + ")");
        }
    }
}
