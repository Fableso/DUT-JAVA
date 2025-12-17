package org.example.orders.model;

import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Data
@SuperBuilder
public abstract class Product {
    protected String id;
    protected String name;
    protected BigDecimal price;
    protected String description;

    public abstract String getProductType();
}

