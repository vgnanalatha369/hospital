package unique;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Retrieve categories from database
        dao.loadCategories();

        // Display unique categories
        System.out.println("\n--- UNIQUE CATEGORIES ---");
        dao.displayCategories();

        // Search category
        System.out.println("\n--- SEARCH CATEGORY ---");
        dao.searchCategory("Electronics");

        // Add new category
        System.out.println("\n--- ADD CATEGORY ---");
        dao.addCategory("Furniture");

        // Display after adding
        System.out.println("\n--- AFTER ADDING ---");
        dao.displayCategories();

        // Remove category
        System.out.println("\n--- REMOVE CATEGORY ---");
        dao.removeCategory("Education");

        // Display after removing
        System.out.println("\n--- AFTER REMOVING ---");
        dao.displayCategories();

        // Display total categories
        System.out.println("\n--- CATEGORY COUNT ---");
        dao.displayCount();
    }
}
