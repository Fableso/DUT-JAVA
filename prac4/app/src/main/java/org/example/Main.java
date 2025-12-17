package org.example;

import org.example.orders.model.*;
import org.example.orders.processor.OrderFactory;
import org.example.orders.processor.OrderProcessor;
import org.example.storage.OrderRepository;
import org.example.storage.OrderStorage;
import org.example.threads.ThreadManager;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Multi-threaded Order Management System ===\n");

        ThreadManager threadManager = new ThreadManager(5);

        OrderStorage<Electronics> electronicsStorage = new OrderStorage<>();
        OrderStorage<Clothing> clothingStorage = new OrderStorage<>();
        OrderStorage<Product> mixedStorage = new OrderStorage<>();

        OrderRepository repository = OrderRepository.getInstance();
        repository.registerStorage(electronicsStorage);
        repository.registerStorage(clothingStorage);
        repository.registerStorage(mixedStorage);

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>();
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>();
        OrderProcessor<Product> mixedProcessor = new OrderProcessor<>();

        System.out.println("Generating orders...\n");
        List<Order<Electronics>> electronicsOrders = new ArrayList<>();
        List<Order<Clothing>> clothingOrders = new ArrayList<>();
        List<Order<Product>> mixedOrders = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            electronicsOrders.add(OrderFactory.createElectronicsOrder(2));
            clothingOrders.add(OrderFactory.createClothingOrder(3));
            mixedOrders.add(OrderFactory.createMixedOrder(1, 2));
        }

        System.out.println("Processing electronics orders...");
        threadManager.submitOrders(
            electronicsOrders,
            electronicsProcessor,
            electronicsStorage,
            order -> {
                System.out.println("  Processing electronics order: " + order.getOrderId());
                order.getProducts().forEach(product -> {
                    System.out.println("    - " + product);
                });
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        );

        System.out.println("\nProcessing clothing orders...");
        threadManager.submitOrders(
            clothingOrders,
            clothingProcessor,
            clothingStorage,
            order -> {
                System.out.println("  Processing clothing order: " + order.getOrderId());
                order.getProducts().forEach(product -> {
                    System.out.println("    - " + product);
                });
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        );

        System.out.println("\nProcessing mixed orders...");
        threadManager.submitOrders(
            mixedOrders,
            mixedProcessor,
            mixedStorage,
            order -> {
                System.out.println("  Processing mixed order: " + order.getOrderId());
                order.getProducts().forEach(product -> {
                    System.out.println("    - " + product);
                });
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        );

        try {
            System.out.println("\nWaiting for all orders to complete (timeout: 30 seconds)...\n");
            boolean completed = threadManager.awaitCompletion(30, java.util.concurrent.TimeUnit.SECONDS);

            if (!completed) {
                System.err.println("WARNING: Some orders did not complete within timeout!");
            } else {
                System.out.println("All orders completed successfully!");
            }
        } catch (InterruptedException e) {
            System.err.println("Processing interrupted: " + e.getMessage());
        }

        System.out.println("\n=== Processing Results ===\n");

        System.out.println("Electronics Orders:");
        List<Order<Electronics>> completedElectronics = electronicsProcessor.filterOrders(
            electronicsStorage.getAllOrders(),
            order -> order.getStatus() == OrderStatus.COMPLETED
        );
        completedElectronics.forEach(order -> {
            double total = electronicsProcessor.calculateTotalPrice(order);
            System.out.println(String.format("  %s - Customer: %s, Total: $%.2f, Products: %d",
                order.getOrderId(), order.getCustomerName(), total, order.getProducts().size()));
        });

        System.out.println("\nClothing Orders:");
        List<Order<Clothing>> completedClothing = clothingProcessor.filterOrders(
            clothingStorage.getAllOrders(),
            order -> order.getStatus() == OrderStatus.COMPLETED
        );
        completedClothing.forEach(order -> {
            double total = clothingProcessor.calculateTotalPrice(order);
            System.out.println(String.format("  %s - Customer: %s, Total: $%.2f, Products: %d",
                order.getOrderId(), order.getCustomerName(), total, order.getProducts().size()));
        });

        System.out.println("\nMixed Orders:");
        List<Order<Product>> completedMixed = mixedProcessor.filterOrders(
            mixedStorage.getAllOrders(),
            order -> order.getStatus() == OrderStatus.COMPLETED
        );
        completedMixed.forEach(order -> {
            double total = mixedProcessor.calculateTotalPrice(order);
            System.out.println(String.format("  %s - Customer: %s, Total: $%.2f, Products: %d",
                order.getOrderId(), order.getCustomerName(), total, order.getProducts().size()));
        });

        System.out.println("\n=== Statistics ===");
        System.out.println("Total orders processed: " + repository.getTotalOrderCount());
        System.out.println("Electronics orders: " + electronicsStorage.getOrderCount());
        System.out.println("Clothing orders: " + clothingStorage.getOrderCount());
        System.out.println("Mixed orders: " + mixedStorage.getOrderCount());
        System.out.println("Thread pool size: " + threadManager.getThreadPoolSize());
        System.out.println("Tasks submitted: " + threadManager.getSubmittedTaskCount());

        double totalRevenue = repository.getAllOrders().stream()
            .mapToDouble(order -> {
                OrderProcessor<Product> processor = new OrderProcessor<>();
                return processor.calculateTotalPrice((Order<Product>) order);
            })
            .sum();
        System.out.println(String.format("Total revenue: $%.2f", totalRevenue));

        System.out.println("\n=== Validation Check ===");
        long validElectronicsOrders = electronicsStorage.getAllOrders().stream()
            .filter(electronicsProcessor::validateOrder)
            .count();
        System.out.println("Valid electronics orders: " + validElectronicsOrders);

        long validClothingOrders = clothingStorage.getAllOrders().stream()
            .filter(clothingProcessor::validateOrder)
            .count();
        System.out.println("Valid clothing orders: " + validClothingOrders);

        threadManager.shutdown();
        System.out.println("\n=== System Shutdown Complete ===");
    }
}

