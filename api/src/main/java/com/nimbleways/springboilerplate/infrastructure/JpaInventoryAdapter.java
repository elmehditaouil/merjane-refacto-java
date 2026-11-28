package com.nimbleways.springboilerplate.infrastructure;

import com.nimbleways.springboilerplate.application.InventoryOrder;
import com.nimbleways.springboilerplate.application.ports.InventoryRepository;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/** Uses the existing schema while keeping JPA entities outside the order use case. */
@Repository
public class JpaInventoryAdapter implements InventoryRepository {
    private final OrderRepository orders;
    private final ProductRepository products;

    public JpaInventoryAdapter(OrderRepository orders, ProductRepository products) {
        this.orders = orders;
        this.products = products;
    }

    @Override
    public Optional<InventoryOrder> findOrder(Long orderId) {
        return orders.findById(orderId).map(order -> new InventoryOrder(order.getId(),
                products.findAllForOrderForUpdate(orderId).stream().map(ProductMapper::toDomain).toList()));
    }

    @Override
    public void updateStock(Long productId, int available) {
        Product product = products.findById(productId)
                .orElseThrow(() -> new IllegalStateException("Loaded product " + productId + " no longer exists"));
        product.setAvailable(available);
        products.save(product);
    }
}
