package org.example.orders.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Order<T extends Product> {
    private String orderId;
    private List<T> products;
    private LocalDateTime orderDate;
    private String customerName;
    private OrderStatus status;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.products = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }

    public void addProduct(T product) {
        products.add(product);
    }

    public void addProducts(List<T> products) {
        this.products.addAll(products);
    }

    @Override
    public String toString() {
        return String.format("Order[id=%s, customer=%s, products=%d, status=%s, date=%s]",
                orderId, customerName, products.size(), status, orderDate);
    }
}

