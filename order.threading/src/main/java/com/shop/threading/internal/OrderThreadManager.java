package com.shop.threading.internal;

import com.shop.processing.OrderProcessor;
import com.shop.storage.GenericOrderException;
import com.shop.storage.OrderRepository;
import com.shop.storage.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderThreadManager {

    public synchronized <T extends Product> void runThreads(List<T> items, OrderRepository repository) {
        List<OrderProcessor<T>> processors = new ArrayList<>();

        for (T item : items) {
            try {
                processors.add(new OrderProcessor<>(item));
            } catch (GenericOrderException e) {
                System.out.println("Пропущено замовлення: " + e.getMessage());
            }
        }

        // Лямбда-вираз для фільтрації та посилання на метод для обробки
        List<OrderProcessor<T>> expensiveOrders = OrderProcessor.filter(
                processors,
                p -> p.getProduct().getPrice() >= 1000.0
        );
        OrderProcessor.executeForEach(expensiveOrders, OrderProcessor::processOrder);

        List<Thread> threads = new ArrayList<>();
        for (OrderProcessor<T> processor : processors) {
            Runnable task = () -> {
                String threadName = Thread.currentThread().getName();
                try {
                    System.out.println("Потік " + threadName + " обробляє: " + processor.getProduct().getName());
                    processor.process();
                    repository.saveOrder(processor.getProduct());
                    Thread.sleep(150);
                } catch (GenericOrderException e) {
                    System.out.println("Помилка узагальнень у потоці " + threadName + ": " + e.getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Потік " + threadName + " перервано.");
                }
            };

            Thread t = new Thread(task, "Worker-" + processor.getProduct().getId());
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Очікування потоку перервано.");
            }
        }
    }
}