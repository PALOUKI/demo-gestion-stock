package com.nitchcorp.dem.infrastructure.repositories;

import com.nitchcorp.dem.domain.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    Optional<Product> findByTrackingId(UUID trackingId);
}
