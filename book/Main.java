package book;

public class Main {

    public static void main(String[] args) {

        BookDAO dao = new BookDAO();

        // Retrieve books from database
        dao.loadBooks();

        // Display all books
        System.out.println("\n--- ALL BOOKS ---");
        dao.displayBooks();

        // Display unique authors
        System.out.println("\n--- UNIQUE AUTHORS ---");
        dao.displayAuthors();

        // Search book
        System.out.println("\n--- SEARCH BOOK ---");
        dao.searchBook(102);

        // Display books by category
        System.out.println("\n--- PROGRAMMING BOOKS ---");
        dao.displayByCategory("Programming");

        // Update available copies
        System.out.println("\n--- UPDATE AVAILABLE COPIES ---");
        dao.updateCopies(101, 15);

        // Display after update
        System.out.println("\n--- AFTER UPDATE ---");
        dao.displayBooks();

        // Delete a book
        System.out.println("\n--- DELETE BOOK ---");
        dao.deleteBook(103);

        // Display books after deletion
        System.out.println("\n--- FINAL BOOK LIST ---");
        dao.displayBooks();

        // Display final unique authors
        System.out.println("\n--- FINAL UNIQUE AUTHORS ---");
        dao.displayAuthors();
    }
}
