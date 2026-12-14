import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Library {
    private static final String DATA_FILE = "data/library-data.ser";
    private LibraryData data;

    public Library() {
        data = loadData();
    }

    private LibraryData loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return new LibraryData();

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return (LibraryData) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load saved data. Starting with an empty library.");
            return new LibraryData();
        }
    }

    public void saveData() {
        File file = new File(DATA_FILE);
        File parent = file.getParentFile();
        if (parent != null) parent.mkdirs();

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(data);
        } catch (IOException e) {
            System.out.println("Warning: Could not save library data: " + e.getMessage());
        }
    }

    public boolean addBook(String id, String title, String author, int copies) {
        if (data.books.containsKey(id) || copies <= 0) return false;
        data.books.put(id, new Book(id, title, author, copies));
        saveData();
        return true;
    }

    public List<Book> getAllBooks() {
        List<Book> result = new ArrayList<>(data.books.values());
        result.sort(Comparator.comparing(Book::getId));
        return result;
    }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book book : data.books.values()) {
            if (book.getTitle().toLowerCase().contains(q)
                    || book.getAuthor().toLowerCase().contains(q)) {
                result.add(book);
            }
        }
        result.sort(Comparator.comparing(Book::getTitle));
        return result;
    }

    public String issueBook(String bookId, String borrower) {
        Book book = data.books.get(bookId);
        if (book == null) return "Book ID not found.";
        if (borrower.isBlank()) return "Borrower name cannot be empty.";
        if (book.getAvailableCopies() == 0) return "No copies are currently available.";

        book.issueCopy();
        data.loans.add(new LoanRecord(bookId, borrower.trim()));
        saveData();
        return "Book issued successfully. Return within 14 days.";
    }

    public String returnBook(String bookId, String borrower) {
        for (int i = data.loans.size() - 1; i >= 0; i--) {
            LoanRecord loan = data.loans.get(i);
            if (loan.isActive() && loan.getBookId().equalsIgnoreCase(bookId)
                    && loan.getBorrower().equalsIgnoreCase(borrower.trim())) {
                double fine = loan.closeLoan();
                Book book = data.books.get(bookId);
                if (book != null) book.returnCopy();
                saveData();
                return String.format("Book returned successfully. Fine: Rs. %.2f", fine);
            }
        }
        return "No active loan found for that book ID and borrower.";
    }

    public List<LoanRecord> getLoans() {
        return new ArrayList<>(data.loans);
    }

    public List<LoanRecord> getOverdueLoans() {
        List<LoanRecord> overdue = new ArrayList<>();
        for (LoanRecord loan : data.loans) {
            if (loan.isActive() && loan.calculateFine(LocalDate.now()) > 0) overdue.add(loan);
        }
        return overdue;
    }
}
