package com.nitchcorp.dem.domain.mappers;

import com.nitchcorp.dem.application.dtos.requests.ProductRequest;
import com.nitchcorp.dem.application.dtos.responses.ProductResponse;
import com.nitchcorp.dem.domain.entities.Product;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        Product product = new Product();
        product.setTrackingId(UUID.randomUUID());
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        return product;
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getTrackingId().toString(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    public void updateEntityFromRequest(ProductRequest request, Product product) {
        if( request.name() != null ) {
            product.setName(request.name());
        }
        if( request.description() != null ) {
            product.setDescription(request.description());
        }
        if( request.price() != null ) {
            product.setPrice(request.price());
        }
        if( request.quantity() != 0  ) {
            product.setQuantity(request.quantity());
        }
    }
}
