package shop;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Retrieve products from database
        dao.loadProducts();

        // Display all products
        System.out.println("\n--- ALL PRODUCTS ---");
        dao.displayProducts();

        // Search product price
        System.out.println("\n--- SEARCH PRODUCT PRICE ---");
        dao.searchPrice(101);

        // Display products costing more than 5000
        System.out.println("\n--- PRODUCTS ABOVE 5000 ---");
        dao.displayExpensiveProducts();

        // Update product price
        System.out.println("\n--- UPDATE PRODUCT PRICE ---");
        dao.updatePrice(103, 2500);

        // Display final product list
        System.out.println("\n--- FINAL PRODUCT LIST ---");
        dao.displayProducts();

        // Display updated price from HashMap
        System.out.println("\n--- UPDATED PRICE IN HASHMAP ---");
        dao.searchPrice(103);
    }
}