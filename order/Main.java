package order;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        try {

            OrderDAO dao = new OrderDAO();

            // Retrieve all orders
            LinkedHashMap<Integer, Order> orders =
                    dao.getAllOrders();

            // Display all orders
            System.out.println("========== ALL ORDERS ==========");

            for (Map.Entry<Integer, Order> entry : orders.entrySet()) {
                entry.getValue().display();
            }

            // Store pending orders in LinkedList
            LinkedList<Order> pendingOrders = new LinkedList<>();

            for (Order order : orders.values()) {

                if (order.getOrderStatus().equalsIgnoreCase("Pending")) {
                    pendingOrders.add(order);
                }
            }

            // Display pending orders
            System.out.println("\n========== PENDING ORDERS ==========");

            for (Order order : pendingOrders) {
                order.display();
            }

            // Process first pending order
            if (!pendingOrders.isEmpty()) {

                Order processedOrder = pendingOrders.removeFirst();

                System.out.println("\n========== PROCESSING ORDER ==========");

                System.out.println("Processing Order ID: "
                        + processedOrder.getOrderId());

                // Update MySQL status
                dao.updateOrderStatus(
                        processedOrder.getOrderId(),
                        "Completed"
                );

                // Update object status
                processedOrder.setOrderStatus("Completed");

                System.out.println("Order processed successfully.");
            }

            // Display remaining pending orders
            System.out.println("\n========== REMAINING PENDING ORDERS ==========");

            for (Order order : pendingOrders) {
                order.display();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
