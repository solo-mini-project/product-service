package org.example.productservice.service.impl;


import lombok.RequiredArgsConstructor;
import org.example.productservice.client.CategoryClient;
import org.example.productservice.client.UserClient;
import org.example.productservice.exception.NotFoundException;
import org.example.productservice.model.dto.request.ProductRequest;
import org.example.productservice.model.dto.response.ApiResponseWithPagination;
import org.example.productservice.model.dto.response.AppUserResponse;
import org.example.productservice.model.dto.response.CategoryResponse;
import org.example.productservice.model.dto.response.ProductResponse;
import org.example.productservice.model.entity.Product;
import org.example.productservice.model.enums.ProductProperty;
import org.example.productservice.repository.ProductRepository;
import org.example.productservice.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static org.example.productservice.model.dto.response.ApiResponseWithPagination.itemsAndPaginationResponse;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final UserClient userClient;
    private final CategoryClient categoryClient;
    @Override
    public ApiResponseWithPagination<ProductResponse> getAllProducts(Integer page, Integer size, ProductProperty properties, Sort.Direction direction) {
        AppUserResponse currentUserProfile = getCurrentUserProfile();
        Page<Product> pageOfCategory = productRepository
                .findAllByUserId(currentUserProfile.getUserId(),(PageRequest.of(page - 1, size, Sort.by(direction,properties.getFieldName()))));

        return itemsAndPaginationResponse(pageOfCategory.map(product -> product.toResponse(currentUserProfile,categoryClient.getCategoryById(product.getCategoryId()).getPayload())));
    }

    @Override
    public ProductResponse getProductById(UUID id) {
        Product productByProductId = getProductByProductId(id);
        CategoryResponse categoryResponse =getCategoryById(productByProductId.getCategoryId());
        return productByProductId.toResponse(getCurrentUserProfile(),categoryResponse);
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        AppUserResponse currentUserProfile = getCurrentUserProfile();
        CategoryResponse categoryResponse = getCategoryById(productRequest.getCategoryId());
        return productRepository.save(productRequest.toEntity(currentUserProfile.getUserId(),productRequest.getCategoryId())).toResponse(currentUserProfile, categoryResponse);
    }
    

    @Override
    public ProductResponse updateProductById(UUID id, ProductRequest productRequest) {
        AppUserResponse currentUserProfile = getCurrentUserProfile();
        CategoryResponse categoryResponse = getCategoryById(productRequest.getCategoryId());
        Product productByProductId = getProductByProductId(id);
        productByProductId.setName(productRequest.getName());
        productByProductId.setQuantity(productRequest.getQuantity());
        productByProductId.setCategoryId(productRequest.getCategoryId());
        productByProductId.setPrice(productRequest.getPrice());
        return productRepository.save(productByProductId).toResponse(currentUserProfile, categoryResponse);
    }

    @Override
    public void deleteProductById(UUID id) {
        productRepository.delete(getProductByProductId(id));

    }
    private AppUserResponse getCurrentUserProfile() {
        AppUserResponse user = userClient.getCurrentUserProfile().getPayload();
        if (user == null) {
            throw new NotFoundException("Current user not found.");
        }
        return user;
    }

    private CategoryResponse getCategoryById(UUID categoryId) {
      return categoryClient.getCategoryById(categoryId).getPayload();
    }

    private Product getProductByProductId(UUID id){
        return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product with id `"+id+"` not found."));
    }
}
