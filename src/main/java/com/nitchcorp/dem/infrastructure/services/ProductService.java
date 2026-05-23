package com.nitchcorp.dem.infrastructure.services;

import com.nitchcorp.dem.application.dtos.requests.ProductRequest;
import com.nitchcorp.dem.application.dtos.responses.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(ProductRequest productRequest, String trackingId);
    ProductResponse getProductByTrackingId(String trackingId);
    List<ProductResponse> getAllProducts();
    void deleteProductByTrackingId(String trackingId);
}
