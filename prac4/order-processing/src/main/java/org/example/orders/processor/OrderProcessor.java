package org.example.orders.processor;

import org.example.orders.exception.OrderProcessingException;
import org.example.orders.model.Order;
import org.example.orders.model.OrderStatus;
import org.example.orders.model.Product;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class OrderProcessor<T extends Product> {

    public void processOrder(Order<T> order, Consumer<Order<T>> processingLogic)
            throws OrderProcessingException {
        try {
            if (order == null) {
                throw new OrderProcessingException("Order cannot be null");
            }

            if (order.getProducts().isEmpty()) {
                throw new OrderProcessingException("Order has no products");
            }

            order.setStatus(OrderStatus.PROCESSING);
            processingLogic.accept(order);
            order.setStatus(OrderStatus.COMPLETED);

        } catch (Exception e) {
            order.setStatus(OrderStatus.FAILED);
            throw new OrderProcessingException("Failed to process order: " + order.getOrderId(), e);
        }
    }

    public List<Order<T>> filterOrders(List<Order<T>> orders, Predicate<Order<T>> filter) {
        return orders.stream()
                .filter(filter)
                .collect(Collectors.toList());
    }

    public void processOrders(List<Order<T>> orders, Consumer<Order<T>> processingLogic) {
        orders.forEach(order -> {
            try {
                processOrder(order, processingLogic);
            } catch (OrderProcessingException e) {
                System.err.println("Error processing order " + order.getOrderId() + ": " + e.getMessage());
            }
        });
    }

    public boolean validateOrder(Order<T> order) {
        return order != null &&
               order.getProducts() != null &&
               !order.getProducts().isEmpty() &&
               order.getCustomerName() != null &&
               !order.getCustomerName().trim().isEmpty();
    }

    public double calculateTotalPrice(Order<T> order) {
        return order.getProducts().stream()
                .mapToDouble(product -> product.getPrice().doubleValue())
                .sum();
    }
}

