package org.example.storage;

import org.example.orders.model.Order;
import org.example.orders.model.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private static OrderRepository instance;
    private final List<OrderStorage<? extends Product>> storages = new ArrayList<>();

    private OrderRepository() {}

    public static synchronized OrderRepository getInstance() {
        if (instance == null) {
            instance = new OrderRepository();
        }
        return instance;
    }

    public <T extends Product> void registerStorage(OrderStorage<T> storage) {
        storages.add(storage);
    }

    public int getTotalOrderCount() {
        return storages.stream()
                .mapToInt(OrderStorage::getOrderCount)
                .sum();
    }

    public List<Order<? extends Product>> getAllOrders() {
        List<Order<? extends Product>> allOrders = new ArrayList<>();
        storages.forEach(storage -> allOrders.addAll(storage.getAllOrders()));
        return allOrders;
    }
}

