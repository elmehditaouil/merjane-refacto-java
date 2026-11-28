package com.nimbleways.springboilerplate.infrastructure;

import com.nimbleways.springboilerplate.domain.InvalidProductException;
import com.nimbleways.springboilerplate.domain.InventoryProduct;
import com.nimbleways.springboilerplate.domain.ProductType;
import com.nimbleways.springboilerplate.entities.Product;

/** Converts the existing database representation into a validated domain snapshot. */
public final class ProductMapper {
    private ProductMapper() { }

    /**
     * Creates a snapshot without modifying the managed entity.
     * @throws InvalidProductException when required inventory values are missing or invalid
     */
    public static InventoryProduct toDomain(Product product) {
        if (product == null || product.getAvailable() == null || product.getLeadTime() == null) {
            throw new InvalidProductException("Product stock and lead time are required");
        }
        return new InventoryProduct(product.getId(), product.getLeadTime(), product.getAvailable(),
                ProductType.fromStoredValue(product.getType()), product.getName(), product.getExpiryDate(),
                product.getSeasonStartDate(), product.getSeasonEndDate());
    }
}
