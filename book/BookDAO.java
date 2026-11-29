package book;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;

public class BookDAO {

    ArrayList<Book> bookList = new ArrayList<>();

    HashSet<String> authors = new HashSet<>();

    // 1. Retrieve books from MySQL
    public void loadBooks() {

        String query = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                int id = rs.getInt("book_id");
                String name = rs.getString("book_name");
                String author = rs.getString("author");
                String category = rs.getString("category");
                int copies = rs.getInt("available_copies");

                Book b = new Book(id, name, author, category, copies);

                // Store complete book object in ArrayList
                bookList.add(b);

                // Store unique author in HashSet
                authors.add(author);
            }

            System.out.println("Books retrieved successfully");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display all books
    public void displayBooks() {

        for (Book b : bookList) {
            b.display();
        }
    }

    // 3. Display unique authors
    public void displayAuthors() {

        System.out.println("Unique Authors:");

        for (String author : authors) {
            System.out.println(author);
        }
    }

    // 4. Search book using book ID
    public void searchBook(int id) {

        boolean found = false;

        for (Book b : bookList) {

            if (b.getBookId() == id) {

                System.out.println("Book Found:");
                b.display();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }
    }

    // 5. Display books by category
    public void displayByCategory(String category) {

        System.out.println("Books in " + category + " category:");

        for (Book b : bookList) {

            if (b.getCategory().equalsIgnoreCase(category)) {
                b.display();
            }
        }
    }

    // 6. Update available copies in MySQL and ArrayList
    public void updateCopies(int id, int newCopies) {

        String query =
            "UPDATE books SET available_copies = ? WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, newCopies);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Book b : bookList) {

                    if (b.getBookId() == id) {

                        b.setAvailableCopies(newCopies);
                        break;
                    }
                }

                System.out.println("Available copies updated successfully");
            }
            else {
                System.out.println("Book ID not found");
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 7. Delete book from MySQL and ArrayList
    public void deleteBook(int id) {

        String query = "DELETE FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                // Remove book from ArrayList
                bookList.removeIf(b -> b.getBookId() == id);

                // Rebuild authors so deleted book's author
                // is removed only if no other book uses that author
                authors.clear();

                for (Book b : bookList) {
                    authors.add(b.getAuthor());
                }

                System.out.println("Book deleted successfully");
            }
            else {
                System.out.println("Book ID not found");
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
