import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();
        boolean running = true;

        System.out.println("=================================");
        System.out.println("     LIBRARY INVENTORY SYSTEM");
        System.out.println("=================================");

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addBook(library);
                case 2 -> showBooks(library.getAllBooks());
                case 3 -> searchBooks(library);
                case 4 -> issueBook(library);
                case 5 -> returnBook(library);
                case 6 -> showLoans(library.getLoans());
                case 7 -> showOverdue(library);
                case 0 -> {
                    library.saveData();
                    running = false;
                    System.out.println("Data saved. Goodbye!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\\n1. Add a book");
        System.out.println("2. View all books");
        System.out.println("3. Search by title or author");
        System.out.println("4. Issue a book");
        System.out.println("5. Return a book");
        System.out.println("6. View loan records");
        System.out.println("7. View overdue loans");
        System.out.println("0. Save and exit");
    }

    private static void addBook(Library library) {
        String id = readText("Book ID: ");
        String title = readText("Title: ");
        String author = readText("Author: ");
        int copies = readInt("Number of copies: ");

        if (library.addBook(id, title, author, copies))
            System.out.println("Book added successfully.");
        else
            System.out.println("Could not add book. Check that the ID is unique and copies are positive.");
    }

    private static void searchBooks(Library library) {
        String query = readText("Enter title or author: ");
        List<Book> results = library.searchBooks(query);
        if (results.isEmpty()) System.out.println("No matching books found.");
        else showBooks(results);
    }

    private static void issueBook(Library library) {
        String id = readText("Book ID to issue: ");
        String borrower = readText("Borrower's name: ");
        System.out.println(library.issueBook(id, borrower));
    }

    private static void returnBook(Library library) {
        String id = readText("Book ID to return: ");
        String borrower = readText("Borrower's name: ");
        System.out.println(library.returnBook(id, borrower));
    }

    private static void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        System.out.println("\\n--- BOOK INVENTORY ---");
        for (Book book : books) System.out.println(book);
    }

    private static void showLoans(List<LoanRecord> loans) {
        if (loans.isEmpty()) {
            System.out.println("No loan records found.");
            return;
        }
        System.out.println("\\n--- LOAN RECORDS ---");
        for (LoanRecord loan : loans) System.out.println(loan);
    }

    private static void showOverdue(Library library) {
        List<LoanRecord> overdue = library.getOverdueLoans();
        if (overdue.isEmpty()) {
            System.out.println("There are no overdue books.");
            return;
        }
        System.out.println("\\n--- OVERDUE LOANS (Rs. 5/day) ---");
        for (LoanRecord loan : overdue) {
            System.out.printf("%s | Current fine: Rs. %.2f%n",
                    loan, loan.calculateFine(java.time.LocalDate.now()));
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
