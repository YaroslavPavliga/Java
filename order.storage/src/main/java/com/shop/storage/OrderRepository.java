package com.shop.storage;

import com.shop.storage.internal.StorageLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

public class OrderRepository {
    private final List<Product> orders = new ArrayList<>();
    private final StorageLog log = new StorageLog();

    public synchronized <T extends Product> void saveOrder(T item) throws GenericOrderException {
        if (item == null) {
            throw new GenericOrderException("Замовлення не може бути порожнім (null).");
        }
        if (item.getPrice() <= 0.0) {
            throw new GenericOrderException("Некоректна ціна замовлення: " + item.getName());
        }
        orders.add(item);
        log.addRecord("Збережено: " + item.getId());
    }

    public synchronized List<Product> getOrders() {
        return Collections.unmodifiableList(new ArrayList<>(orders));
    }

    public synchronized List<Product> filterOrders(Predicate<Product> filter) {
        return orders.stream()
                .filter(filter)
                .toList();
    }
}