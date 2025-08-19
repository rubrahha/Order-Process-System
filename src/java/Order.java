import java.util.*;

public class Order {
    private String orderId;
    private String customerId;
    private double totalAmount;
    private OrderStatus status;
    
    public Order(String orderId, String customerId, double totalAmount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.status = OrderStatus.PENDING;
    }
    
    public String getOrderId() { return orderId; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public double getTotalAmount() { return totalAmount; }
    
    @Override
    public String toString() {
        return "Order: " + orderId + " - Status: " + status;
    }
}
