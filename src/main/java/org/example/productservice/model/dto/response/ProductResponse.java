package org.example.productservice.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {
    private UUID productId;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private CategoryResponse categoryResponse;
    private AppUserResponse userResponse;
}
