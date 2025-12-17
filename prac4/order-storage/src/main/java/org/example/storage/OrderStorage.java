package org.example.storage;

import org.example.orders.model.Order;
import org.example.orders.model.OrderStatus;
import org.example.orders.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class OrderStorage<T extends Product> {
    private final Map<String, Order<T>> orders = new ConcurrentHashMap<>();

    public synchronized void addOrder(Order<T> order) {
        if (order != null && order.getOrderId() != null) {
            orders.put(order.getOrderId(), order);
        }
    }

    public Order<T> getOrder(String orderId) {
        return orders.get(orderId);
    }

    public List<Order<T>> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public List<Order<T>> getOrdersByStatus(OrderStatus status) {
        return orders.values().stream()
                .filter(order -> order.getStatus() == status)
                .collect(Collectors.toList());
    }

    public synchronized Order<T> removeOrder(String orderId) {
        return orders.remove(orderId);
    }

    public int getOrderCount() {
        return orders.size();
    }

    public synchronized void clear() {
        orders.clear();
    }

    public boolean containsOrder(String orderId) {
        return orders.containsKey(orderId);
    }
}

