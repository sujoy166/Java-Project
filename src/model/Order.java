package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class Order {
    private int orderId;
    private String customerName;
    private String address;
    private String phone;
    private HashMap<Product, Integer> items;
    private double total;
    private LocalDateTime orderDate;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Order(int orderId, String customerName, String address, String phone, 
                 HashMap<Product, Integer> items, double total) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.address = address;
        this.phone = phone;
        this.items = new HashMap<>(items);  // Deep copy
        this.total = total;
        this.orderDate = LocalDateTime.now();
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public HashMap<Product, Integer> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public String getFormattedDate() {
        return orderDate.format(formatter);
    }

    @Override
    public String toString() {
        return String.format("Order #%d | %s | %s | ৳%.0f", orderId, customerName, getFormattedDate(), total);
    }
}
