package org.example.threads;

import org.example.orders.model.Order;
import org.example.orders.model.Product;
import org.example.orders.processor.OrderProcessor;
import org.example.storage.OrderStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Consumer;

public class ThreadManager {
    private final ExecutorService executorService;
    private final int threadPoolSize;
    private final List<CompletableFuture<Void>> futures;

    public ThreadManager(int threadPoolSize) {
        this.threadPoolSize = threadPoolSize;
        this.executorService = Executors.newFixedThreadPool(threadPoolSize);
        this.futures = new ArrayList<>();
    }

    public <T extends Product> CompletableFuture<Void> submitOrder(
            Order<T> order,
            OrderProcessor<T> processor,
            OrderStorage<T> storage,
            Consumer<Order<T>> processingLogic) {

        String workerName = String.format("Worker-%d", futures.size() + 1);

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            OrderWorker<T> worker = new OrderWorker<>(workerName, order, processor, storage, processingLogic);
            worker.run();
        }, executorService)
        .exceptionally(throwable -> {
            System.err.println(String.format("[%s] Order processing failed: %s",
                    workerName, throwable.getMessage()));
            return null;
        });

        futures.add(future);
        return future;
    }

    public <T extends Product> CompletableFuture<Void> submitOrders(
            List<Order<T>> orders,
            OrderProcessor<T> processor,
            OrderStorage<T> storage,
            Consumer<Order<T>> processingLogic) {

        List<CompletableFuture<Void>> orderFutures = orders.stream()
                .map(order -> submitOrder(order, processor, storage, processingLogic))
                .toList();

        return CompletableFuture.allOf(orderFutures.toArray(new CompletableFuture[0]));
    }

    public boolean awaitCompletion(long timeout, TimeUnit unit) throws InterruptedException {
        try {
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                    .orTimeout(timeout, unit)
                    .join();
            return true;
        } catch (CompletionException e) {
            if (e.getCause() instanceof TimeoutException) {
                System.err.println("Timeout: Not all tasks completed within " + timeout + " " + unit);
                return false;
            }
            System.err.println("Task execution failed: " + e.getMessage());
            return false;
        }
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public int getThreadPoolSize() {
        return threadPoolSize;
    }

    public int getSubmittedTaskCount() {
        return futures.size();
    }

    public List<CompletableFuture<Void>> getFutures() {
        return new ArrayList<>(futures);
    }
}

