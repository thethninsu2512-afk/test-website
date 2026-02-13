import java.util.HashMap;
import java.util.Scanner;

public class LibrarySystem {

    // Store books as: Title -> Quantity
    static HashMap<String, Integer> library = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;
        System.out.println("Welcome to the Library System 📚");

        while (running) {
            try {
                System.out.println("\nMenu:");
                System.out.println("1. Add Books");
                System.out.println("2. Borrow Books");
                System.out.println("3. Return Books");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");

                int choice = scanner.nextInt();
                scanner.nextLine(); // clear buffer

                switch (choice) {
                    case 1:
                        addBooks();
                        break;
                    case 2:
                        borrowBooks();
                        break;
                    case 3:
                        returnBooks();
                        break;
                    case 4:
                        System.out.println("Goodbye! Thanks for using the library 😊");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 1–4.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
                scanner.nextLine(); // clear bad input
            }
        }
    }

    // ------------------ METHODS ------------------

    static void addBooks() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (library.containsKey(title)) {
            library.put(title, library.get(title) + quantity);
            System.out.println("Book already exists. Quantity updated.");
        } else {
            library.put(title, quantity);
            System.out.println("New book added to the library.");
        }
    }

    static void borrowBooks() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        if (!library.containsKey(title)) {
            System.out.println("Book not found in the library.");
            return;
        }

        System.out.print("Enter number of books to borrow: ");
        int amount = scanner.nextInt();
        scanner.nextLine();

        int available = library.get(title);

        if (amount <= available) {
            library.put(title, available - amount);
            System.out.println("Book(s) borrowed successfully. Enjoy reading!");
        } else {
            System.out.println("Not enough copies available.");
        }
    }

    static void returnBooks() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        if (!library.containsKey(title)) {
            System.out.println("This book does not belong to the library.");
            return;
        }

        System.out.print("Enter number of books to return: ");
        int amount = scanner.nextInt();
        scanner.nextLine();

        library.put(title, library.get(title) + amount);
        System.out.println("Book(s) returned successfully. Thank you!");
    }
}
