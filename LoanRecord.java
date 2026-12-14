import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int LOAN_DAYS = 14;
    public static final double FINE_PER_DAY = 5.0;

    private final String bookId;
    private final String borrower;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public LoanRecord(String bookId, String borrower) {
        this.bookId = bookId;
        this.borrower = borrower;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(LOAN_DAYS);
    }

    public String getBookId() { return bookId; }
    public String getBorrower() { return borrower; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isActive() { return returnDate == null; }

    public double calculateFine(LocalDate date) {
        long overdueDays = ChronoUnit.DAYS.between(dueDate, date);
        return Math.max(0, overdueDays) * FINE_PER_DAY;
    }

    public double closeLoan() {
        if (!isActive()) throw new IllegalStateException("This loan has already been returned.");
        returnDate = LocalDate.now();
        return calculateFine(returnDate);
    }

    @Override
    public String toString() {
        String status = isActive() ? "ISSUED" : "RETURNED on " + returnDate;
        return String.format("Book ID: %s | Borrower: %s | Due: %s | %s",
                bookId, borrower, dueDate, status);
    }
}
