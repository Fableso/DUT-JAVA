package org.example.orders.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;
    private String category;

    @Override
    public String getProductType() {
        return "Electronics";
    }

    @Override
    public String toString() {
        return String.format("Electronics[id=%s, name=%s, price=%s, brand=%s, warranty=%d months, category=%s]",
                id, name, price, brand, warrantyMonths, category);
    }
}


