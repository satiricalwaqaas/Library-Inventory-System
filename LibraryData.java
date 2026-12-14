import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class LibraryData implements Serializable {
    private static final long serialVersionUID = 1L;

    final HashMap<String, Book> books = new HashMap<>();
    final ArrayList<LoanRecord> loans = new ArrayList<>();
}
