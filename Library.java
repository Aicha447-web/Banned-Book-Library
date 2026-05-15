import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
        loadDefaultBooks();
    }

    private void loadDefaultBooks() {
        books.add(new Book("The Catcher in the Rye", "J.D. Salinger", "1951", "Offensive language and sexual content"));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "1960", "Racial slurs and themes of racism"));
        books.add(new Book("1984", "George Orwell", "1949", "Dystopian political themes and sexual content"));
        books.add(new Book("Brave New World", "Aldous Huxley", "1932", "Sexual content and anti-family themes"));
        books.add(new Book("The Color Purple", "Alice Walker", "1982", "Sexual violence and offensive language"));
        books.add(new Book("Of Mice and Men", "John Steinbeck", "1937", "Profanity and racial slurs"));
        books.add(new Book("Harry Potter Series", "J.K. Rowling", "1997", "Themes of witchcraft and anti-Christian content"));
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library has no books.");
            return;
        }
        System.out.println("\nAll Books in the Library:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    public void searchBooks(String query) {
        String lower = query.toLowerCase();
        ArrayList<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(lower) ||
                book.getAuthor().toLowerCase().contains(lower)) {
                results.add(book);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No books found matching \"" + query + "\".");
        } else {
            System.out.println("\nSearch Results:");
            for (Book book : results) {
                book.displayDetails();
            }
        }
    }

    public void addBook(Book book) {
        for (Book existing : books) {
            if (existing.getTitle().equalsIgnoreCase(book.getTitle())) {
                System.out.println("A book with that title already exists in the library.");
                return;
            }
        }
        books.add(book);
    }

    public void removeBook(String title) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                books.remove(i);
                System.out.println("\"" + title + "\" has been removed from the library.");
                return;
            }
        }
        System.out.println("No book with that title was found.");
    }
}
