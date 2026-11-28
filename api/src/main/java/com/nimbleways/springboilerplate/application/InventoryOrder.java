package com.nimbleways.springboilerplate.application;


import com.nimbleways.springboilerplate.domaine.InventoryProduct;

import java.util.List;

/** A loaded order with one requested unit per product, matching the existing order model. */
public record InventoryOrder(Long id, List<InventoryProduct> products) {
    public InventoryOrder {
        products = List.copyOf(products);
    }
}
