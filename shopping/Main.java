package shopping;

public class Main {

    public static void main(String[] args) {

        OrderDAO dao = new OrderDAO();

        // Creating Customer objects
        Customer c1 = new Customer(
            1, "Rahul", "rahul@gmail.com"
        );

        Customer c2 = new Customer(
            2, "Priya", "priya@gmail.com"
        );

        // Creating Product objects
        Product p1 = new Product(
            101, "Laptop", 50000
        );

        Product p2 = new Product(
            102, "Mobile", 20000
        );

        // Inserting customers
        dao.insertCustomer(c1);
        dao.insertCustomer(c2);

        // Inserting products
        dao.insertProduct(p1);
        dao.insertProduct(p2);

        // Creating Order objects using Composition
        Order o1 = new Order(1001, c1, p1, 2);

        Order o2 = new Order(1002, c2, p2, 1);

        // Inserting orders
        dao.insertOrder(o1);
        dao.insertOrder(o2);

        // Displaying order details using JOIN
        dao.displayOrders();

        dao.closeConnection();
    }
}
