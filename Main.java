import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        System.out.println("Welcome to the Banned Book Library");

        while (choice != 5) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. View all books");
            System.out.println("2. Search for a book");
            System.out.println("3. Add a book");
            System.out.println("4. Remove a book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;
                case 2:
                    System.out.print("Enter title or author to search: ");
                    String query = scanner.nextLine().trim();
                    library.searchBooks(query);
                    break;
                case 3:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine().trim();
                    System.out.print("Enter year published: ");
                    String year = scanner.nextLine().trim();
                    System.out.print("Enter reason banned: ");
                    String reason = scanner.nextLine().trim();
                    library.addBook(new Book(title, author, year, reason));
                    System.out.println("Book added successfully.");
                    break;
                case 4:
                    System.out.print("Enter the title of the book to remove: ");
                    String removeTitle = scanner.nextLine().trim();
                    library.removeBook(removeTitle);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }

        scanner.close();
    }
}
