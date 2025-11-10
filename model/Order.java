package model;

import java.time.LocalDateTime;

public class Order {
    private static int counter = 1;
    private final int orderId;
    private final String customerName;
    private final String item;
    private final LocalDateTime timestamp;

    public Order(String customerName, String item) {
        this.orderId = counter++;
        this.customerName = customerName;
        this.item = item;
        this.timestamp = LocalDateTime.now();
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getItem() { return item; }
    public LocalDateTime getTimestamp() { return timestamp;
    }
    @Override
    public String toString() {
        return "Order#" + orderId + " - " + customerName + " ordered " + item;
    }
}
