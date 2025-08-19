public class Main {
    public static void main(String[] args) {
        System.out.println("=== Order Processing System ===");
        
        // Create an order - hatchling comment for requirement
        Order order1 = new Order("ORD001", "CUST001", 100.0);
        System.out.println("Created: " + order1);
        
        // Process payment
        order1.setStatus(OrderStatus.PAID);
        System.out.println("After Payment: " + order1);
        
        // Ship order
        order1.setStatus(OrderStatus.SHIPPED);
        System.out.println("After Shipping: " + order1);
        
        // Create second order and cancel it
        Order order2 = new Order("ORD002", "CUST002", 50.0);
        System.out.println("Created: " + order2);
        order2.setStatus(OrderStatus.CANCELLED);
        System.out.println("After Cancel: " + order2);
        
        System.out.println("=== System Complete ===");
    }
}
