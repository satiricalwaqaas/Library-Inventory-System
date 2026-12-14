import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void issueCopy() {
        if (availableCopies <= 0) throw new IllegalStateException("No copies available.");
        availableCopies--;
    }

    public void returnCopy() {
        if (availableCopies >= totalCopies) throw new IllegalStateException("All copies are already in the library.");
        availableCopies++;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | %s by %s | Available: %d/%d",
                id, title, author, availableCopies, totalCopies);
    }
}
