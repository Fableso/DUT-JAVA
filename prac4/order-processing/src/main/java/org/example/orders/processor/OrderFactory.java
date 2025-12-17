package org.example.orders.processor;

import com.github.javafaker.Faker;
import org.example.orders.model.Clothing;
import org.example.orders.model.Electronics;
import org.example.orders.model.Order;
import org.example.orders.model.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OrderFactory {
    private static final Faker faker = new Faker();

    public static Order<Electronics> createElectronicsOrder(int productCount) {
        Order<Electronics> order = new Order<>(
                UUID.randomUUID().toString(),
                faker.name().fullName()
        );

        List<Electronics> electronics = new ArrayList<>();
        for (int i = 0; i < productCount; i++) {
            electronics.add(createElectronicsProduct());
        }
        order.addProducts(electronics);

        return order;
    }

    public static Order<Clothing> createClothingOrder(int productCount) {
        Order<Clothing> order = new Order<>(
                UUID.randomUUID().toString(),
                faker.name().fullName()
        );

        List<Clothing> clothes = new ArrayList<>();
        for (int i = 0; i < productCount; i++) {
            clothes.add(createClothingProduct());
        }
        order.addProducts(clothes);

        return order;
    }

    public static Electronics createElectronicsProduct() {
        return Electronics.builder()
                .id(UUID.randomUUID().toString())
                .name(faker.commerce().productName())
                .price(BigDecimal.valueOf(faker.number().randomDouble(2, 50, 5000))
                        .setScale(2, RoundingMode.HALF_UP))
                .description(faker.lorem().sentence())
                .brand(faker.company().name())
                .warrantyMonths(faker.number().numberBetween(6, 36))
                .category(faker.options().option("Smartphone", "Laptop", "Tablet", "Smartwatch", "Camera"))
                .build();
    }

    public static Clothing createClothingProduct() {
        return Clothing.builder()
                .id(UUID.randomUUID().toString())
                .name(faker.commerce().productName())
                .price(BigDecimal.valueOf(faker.number().randomDouble(2, 10, 500))
                        .setScale(2, RoundingMode.HALF_UP))
                .description(faker.lorem().sentence())
                .size(faker.options().option("XS", "S", "M", "L", "XL", "XXL"))
                .color(faker.color().name())
                .material(faker.options().option("Cotton", "Polyester", "Wool", "Silk", "Denim"))
                .build();
    }

    public static Order<Product> createMixedOrder(int electronicsCount, int clothingCount) {
        Order<Product> order = new Order<>(
                UUID.randomUUID().toString(),
                faker.name().fullName()
        );

        for (int i = 0; i < electronicsCount; i++) {
            order.addProduct(createElectronicsProduct());
        }

        for (int i = 0; i < clothingCount; i++) {
            order.addProduct(createClothingProduct());
        }

        return order;
    }
}

