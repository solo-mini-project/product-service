package org.example.productservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.productservice.model.dto.request.ProductRequest;
import org.example.productservice.model.dto.response.*;
import org.example.productservice.model.enums.ProductProperty;
import org.example.productservice.service.ProductService;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Product")
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ProductController extends BaseResponse {
    private final ProductService productService;
    @Operation(summary = "Get all products")
    @GetMapping
    public ResponseEntity<ApiResponse<ApiResponseWithPagination<ProductResponse>>> getAllProducts(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size, @RequestParam ProductProperty properties, @RequestParam Sort.Direction direction) {
        return responseEntity(true, "All products retrieved successfully.", HttpStatus.OK, productService.getAllProducts(page,size,properties, direction));
    }
    @Operation(summary = "Get product by id")
    @GetMapping("{product-id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable("product-id") UUID id) {
        return responseEntity(true, "Product by id retrieved successfully.", HttpStatus.OK, productService.getProductById(id));
    }
    @Operation(summary = "Create a new product")
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@RequestBody ProductRequest productRequest) {
        return responseEntity(true, "Product created successfully.", HttpStatus.OK, productService.createProduct(productRequest));
    }
    @Operation(summary = "Update product by id")
    @PutMapping("{product-id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProductById(@PathVariable("product-id") UUID id,@RequestBody ProductRequest productRequest) {
        return responseEntity(true, "Product by id updated successfully.", HttpStatus.OK, productService.updateProductById(id,productRequest));
    }
    @Operation(summary = "Delete cateproductgory by id")
    @DeleteMapping("{product-id}")
    public ResponseEntity<ApiResponse<ProductResponse>> deleteProductById(@PathVariable("product-id") UUID id) {
        productService.deleteProductById(id);
        return responseEntity(true, "Product by id deleted successfully.", HttpStatus.OK);
    }
}
