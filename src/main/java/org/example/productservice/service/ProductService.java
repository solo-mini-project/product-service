package org.example.productservice.service;

import org.example.productservice.model.dto.request.ProductRequest;
import org.example.productservice.model.dto.response.ApiResponseWithPagination;
import org.example.productservice.model.dto.response.ProductResponse;
import org.example.productservice.model.enums.ProductProperty;
import org.springframework.data.domain.Sort;

import java.util.UUID;

public interface ProductService {
    ProductResponse getProductById(UUID id);

    ProductResponse createProduct(ProductRequest productRequest);

    ProductResponse updateProductById(UUID id, ProductRequest productRequest);

    void deleteProductById(UUID id);

    ApiResponseWithPagination<ProductResponse> getAllProducts(Integer page, Integer size, ProductProperty properties, Sort.Direction direction);
}
