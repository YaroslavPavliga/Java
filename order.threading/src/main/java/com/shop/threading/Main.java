package com.shop.threading;

import com.github.javafaker.Faker;
import com.shop.storage.Clothing;
import com.shop.storage.Electronics;
import com.shop.storage.OrderCategory;
import com.shop.storage.OrderRepository;
import com.shop.storage.Product;
import com.shop.threading.internal.OrderThreadManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        Faker faker = new Faker(new Locale("uk"));
        OrderRepository repository = new OrderRepository();
        OrderThreadManager threadManager = new OrderThreadManager();

        List<Product> orders = new ArrayList<>();
        for (int i = 1; i <= 2; i++) {
            orders.add(Electronics.builder()
                    .id("EL-" + i)
                    .name(faker.commerce().productName())
                    .price(Math.round(faker.number().randomDouble(2, 1200, 15000) * 100.0) / 100.0)
                    .category(OrderCategory.ELECTRONICS)
                    .brand(faker.company().name())
                    .warrantyMonths(12 * i)
                    .build());

            orders.add(Clothing.builder()
                    .id("CL-" + i)
                    .name(faker.commerce().productName())
                    .price(Math.round(faker.number().randomDouble(2, 400, 3500) * 100.0) / 100.0)
                    .category(OrderCategory.CLOTHING)
                    .size(i == 1 ? "M" : "L")
                    .material(faker.commerce().material())
                    .build());
        }

        threadManager.runThreads(orders, repository);

        System.out.println("\nУсі збережені замовлення:");
        repository.getOrders().forEach(System.out::println);

        List<Product> clothingList = repository.filterOrders(p -> p instanceof Clothing);
        System.out.println("\nКількість замовлень типу Clothing: " + clothingList.size());
    }
}