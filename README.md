# Library Inventory & Book Lending System

A Java console application for managing a small library's inventory and book lending.

## Features
- Add books with a unique book ID and copy count
- View all books and available copies
- Search books by title or author
- Issue books to borrowers
- Return books and calculate overdue fines
- View current and historical loan records
- Save records between runs using Java object serialization

## Technologies
- Java
- Collections: `HashMap` and `ArrayList`
- File handling and object serialization
- `LocalDate` for issue dates, due dates, and fine calculation

## Lending rules
- Loan period: 14 days
- Overdue fine: Rs. 5 per day
- Fine is calculated when a book is returned and shown for active overdue loans.

## Project structure
```text
Library-Inventory-System/
├── src/
│   ├── Book.java
│   ├── LoanRecord.java
│   ├── LibraryData.java
│   ├── Library.java
│   └── Main.java
├── data/
│   └── (saved data is created automatically)
├── .gitignore
└── README.md
```

## Run the project

Requires JDK 17 or later.

From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

The application creates `data/library-data.ser` automatically when records are saved. Keep this file if you want to preserve your local library records.

## Example workflow
1. Add a book with ID `B101`.
2. Search for it by title or author.
3. Issue it to a borrower.
4. Return it using the same book ID and borrower name.
5. Check the fine if it is returned after the due date.

## Note
This is an educational console project. It stores data locally and is intended for learning Java collections, OOP, and serialization.
