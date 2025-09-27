package org.example.productservice.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ProductProperty {
    PRODUCT_ID("id"),
    PRODUCT_NAME("name"),
    PRODUCT_PRICE("price"),
    PRODUCT_QUANTITY("quantity");
    private final String fieldName;
}
