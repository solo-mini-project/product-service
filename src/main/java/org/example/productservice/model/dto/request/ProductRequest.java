package org.example.productservice.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.productservice.model.entity.Product;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequest {
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private UUID categoryId;



    public Product toEntity(String userId, UUID categoryId) {
        return Product.builder()
                .name(name)
                .price(price)
                .quantity(quantity)
                .userId(userId)
                .categoryId(categoryId)
                .build();
    }
}
