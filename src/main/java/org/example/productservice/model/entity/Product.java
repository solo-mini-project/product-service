package org.example.productservice.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.productservice.model.dto.response.AppUserResponse;
import org.example.productservice.model.dto.response.CategoryResponse;
import org.example.productservice.model.dto.response.ProductResponse;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "products")
@Entity
public class Product {
    @Id
    @GeneratedValue
    @Column(name = "product_id")
    private UUID id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private UUID categoryId;
    private String userId;

    public ProductResponse toResponse(AppUserResponse currentUserProfile, CategoryResponse categoryResponse) {
        return ProductResponse.builder()
                .productId(id)
                .name(name)
                .price(price)
                .quantity(quantity)
                .categoryResponse(categoryResponse)
                .userResponse(currentUserProfile)
                .build();
    }
}
