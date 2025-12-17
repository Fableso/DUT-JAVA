package org.example.orders.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Clothing extends Product {
    private String size;
    private String color;
    private String material;

    @Override
    public String getProductType() {
        return "Clothing";
    }

    @Override
    public String toString() {
        return String.format("Clothing[id=%s, name=%s, price=%s, size=%s, color=%s, material=%s]",
                id, name, price, size, color, material);
    }
}

