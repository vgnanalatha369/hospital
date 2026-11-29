package order;

public class Order {

    int orderId;
    String customerName;
    String productName;
    double totalAmount;
    String orderStatus;

    public Order(int orderId, String customerName,
                 String productName, double totalAmount,
                 String orderStatus) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void display() {
        System.out.println(
            orderId + " | " + customerName + " | " +
            productName + " | " + totalAmount + " | " +
            orderStatus
        );
    }
}
