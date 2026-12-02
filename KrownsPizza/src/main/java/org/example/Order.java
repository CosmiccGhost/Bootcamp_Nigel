package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<MenuItem> items;
    private LocalDateTime orderDate;

    public Order() {
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }

        return total;
    }
    public String getOrderDetails() {

        String details = "===== ORDER DETAILS =====\n";

        for (MenuItem item : items) {
            details += item.getDescription() + "\n";
            details += "-------------------------\n";
        }

        details += "Total: $" + getTotal() + "\n";

        return details;
    }
}