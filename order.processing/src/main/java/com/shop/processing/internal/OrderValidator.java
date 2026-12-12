package com.shop.processing.internal;

import com.shop.storage.GenericOrderException;
import com.shop.storage.Product;

public class OrderValidator {
    public void validate(Product product) throws GenericOrderException {
        if (product == null || product.getPrice() <= 0.0) {
            throw new GenericOrderException("Помилка валідації узагальненого замовлення.");
        }
    }
}