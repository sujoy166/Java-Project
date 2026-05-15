package model;

import java.util.HashMap;
import java.util.Set;

public class Cart {
    private static Cart instance;
    private HashMap<Product, Integer> items;

    private Cart() {
        this.items = new HashMap<>();
    }

    public static Cart getInstance() {
        if (instance == null) {
            instance = new Cart();
        }
        return instance;
    }

    public void addItem(Product product, int quantity) {
        if (quantity <= 0) return;
        
        if (items.containsKey(product)) {
            items.put(product, items.get(product) + quantity);
        } else {
            items.put(product, quantity);
        }
    }

    public void removeItem(Product product) {
        items.remove(product);
    }

    public void updateQuantity(Product product, int quantity) {
        if (quantity <= 0) {
            removeItem(product);
        } else {
            items.put(product, quantity);
        }
    }

    public double getTotal() {
        double total = 0;
        for (Product product : items.keySet()) {
            total += product.getPrice() * items.get(product);
        }
        return total;
    }

    public int getItemCount() {
        int count = 0;
        for (Integer qty : items.values()) {
            count += qty;
        }
        return count;
    }

    public void clearCart() {
        items.clear();
    }

    public HashMap<Product, Integer> getItems() {
        return new HashMap<>(items);
    }

    public Set<Product> getProducts() {
        return items.keySet();
    }

    public Integer getQuantity(Product product) {
        return items.get(product);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
