package customer;

public class Main {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

        // Retrieve customers from database
        dao.loadCustomers();

        // Display all customers
        System.out.println("\n--- ALL CUSTOMERS ---");
        dao.displayCustomers();

        // Search customer
        System.out.println("\n--- SEARCH CUSTOMER ---");
        dao.searchCustomer(103);

        // Display first customer
        System.out.println("\n--- FIRST CUSTOMER ---");
        dao.displayFirstCustomer();

        // Display last customer
        System.out.println("\n--- LAST CUSTOMER ---");
        dao.displayLastCustomer();

        // Update phone number
        System.out.println("\n--- UPDATE PHONE NUMBER ---");
        dao.updatePhoneNumber(102, "9123456789");

        // Display after update
        System.out.println("\n--- AFTER UPDATE ---");
        dao.displayCustomers();

        // Display total customers
        System.out.println("\n--- CUSTOMER COUNT ---");
        dao.displayCount();
    }
}
