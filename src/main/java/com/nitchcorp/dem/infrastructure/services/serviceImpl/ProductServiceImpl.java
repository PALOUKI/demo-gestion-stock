package com.nitchcorp.dem.infrastructure.services.serviceImpl;

import com.nitchcorp.dem.application.dtos.requests.ProductRequest;
import com.nitchcorp.dem.application.dtos.responses.ProductResponse;
import com.nitchcorp.dem.domain.entities.Product;
import com.nitchcorp.dem.domain.mappers.ProductMapper;
import com.nitchcorp.dem.infrastructure.repositories.ProductRepository;
import com.nitchcorp.dem.infrastructure.services.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = productMapper.toEntity(productRequest);
        productRepository.save(product);
        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(ProductRequest productRequest, String trackingId) {
        Product productInDB = existProduct(trackingId);
        productMapper.updateEntityFromRequest(productRequest, productInDB);
        productRepository.save(productInDB);
        return productMapper.toResponse(productInDB);
    }

    @Override
    public ProductResponse getProductByTrackingId(String trackingId) {
        Product productInDB = existProduct(trackingId);
        return productMapper.toResponse(productInDB);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProductByTrackingId(String trackingId) {
        Product productInDB = existProduct(trackingId);
        productRepository.delete(productInDB);
    }

    private Product existProduct(String trackingId) {
        return productRepository.findByTrackingId(UUID.fromString(trackingId))
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }
}
