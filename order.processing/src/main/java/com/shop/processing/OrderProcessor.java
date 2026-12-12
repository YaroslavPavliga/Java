package com.shop.processing;

import com.shop.processing.internal.OrderValidator;
import com.shop.storage.GenericOrderException;
import com.shop.storage.Product;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class OrderProcessor<T extends Product> {
    private final T product;
    private final OrderValidator validator = new OrderValidator();

    public OrderProcessor(T product) throws GenericOrderException {
        validator.validate(product);
        this.product = product;
    }

    public T getProduct() {
        return product;
    }

    public void process() throws GenericOrderException {
        validator.validate(product);
        System.out.println("Обробка замовлення [" + product.getCategory().getTitle() + "]: "
                + product.getName() + " — " + product.getPrice() + " грн");
    }

    public static <E extends Product> void processOrder(OrderProcessor<E> processor) {
        try {
            processor.process();
        } catch (GenericOrderException e) {
            System.out.println("Виняток при обробці замовлення: " + e.getMessage());
        }
    }

    public static <E extends Product> List<OrderProcessor<E>> filter(
            List<OrderProcessor<E>> list,
            Predicate<OrderProcessor<E>> predicate) {
        return list.stream()
                .filter(predicate)
                .toList();
    }

    public static <E extends Product> void executeForEach(
            List<OrderProcessor<E>> list,
            Consumer<OrderProcessor<E>> action) {
        list.forEach(action);
    }
}