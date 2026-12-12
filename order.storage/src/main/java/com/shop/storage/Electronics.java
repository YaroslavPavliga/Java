package com.shop.storage;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@ToString(callSuper = true)
public class Electronics extends Product {
    private final String brand;
    private final int warrantyMonths;
}