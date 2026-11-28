package com.nimbleways.springboilerplate.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimbleways.springboilerplate.entities.Product;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    Optional<Product> findFirstByName(String name);

    /** Locks shared stock in identifier order until the processing transaction finishes. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Order o join o.items p where o.id = :orderId order by p.id")
    List<Product> findAllForOrderForUpdate(@Param("orderId") Long orderId);
}
