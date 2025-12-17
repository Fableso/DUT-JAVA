package org.example.threads;

import org.example.orders.exception.OrderProcessingException;
import org.example.orders.model.Order;
import org.example.orders.model.Product;
import org.example.orders.processor.OrderProcessor;
import org.example.storage.OrderStorage;

import java.util.function.Consumer;

public class OrderWorker<T extends Product> implements Runnable {
    private final Order<T> order;
    private final OrderProcessor<T> processor;
    private final OrderStorage<T> storage;
    private final Consumer<Order<T>> processingLogic;
    private final String workerName;

    public OrderWorker(String workerName, Order<T> order, OrderProcessor<T> processor,
                       OrderStorage<T> storage, Consumer<Order<T>> processingLogic) {
        this.workerName = workerName;
        this.order = order;
        this.processor = processor;
        this.storage = storage;
        this.processingLogic = processingLogic;
    }

    @Override
    public void run() {
        try {
            System.out.printf("[%s] Starting to process order: %s%n",
                    workerName, order.getOrderId());

            processor.processOrder(order, processingLogic);

            storage.addOrder(order);

            System.out.printf("[%s] Successfully processed order: %s (Total: $%.2f)%n",
                    workerName, order.getOrderId(), processor.calculateTotalPrice(order));

        } catch (OrderProcessingException e) {
            System.err.printf("[%s] Failed to process order %s: %s%n",
                    workerName, order.getOrderId(), e.getMessage());
        } catch (Exception e) {
            System.err.printf("[%s] Unexpected error processing order %s: %s%n",
                    workerName, order.getOrderId(), e.getMessage());
        }
    }
}

