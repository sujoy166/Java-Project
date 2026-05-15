package model;

import java.util.ArrayList;
import java.util.List;

public class OrderHistory {
    private static OrderHistory instance;
    private List<Order> orders;

    private OrderHistory() {
        this.orders = new ArrayList<>();
    }

    public static OrderHistory getInstance() {
        if (instance == null) {
            instance = new OrderHistory();
        }
        return instance;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public Order getOrderById(int orderId) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                return order;
            }
        }
        return null;
    }

    public int getTotalOrders() {
        return orders.size();
    }

    public void clear() {
        orders.clear();
    }
}
