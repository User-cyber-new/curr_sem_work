package org.example.mebkuch.infrastructure.persistence.mapper.product;

import org.example.mebkuch.domain.models.product.ProductStatusModel;
import org.example.mebkuch.infrastructure.persistence.entities.products.ProductStatusEntity;

public class ProductStatusModelEntityMapper {

    public static ProductStatusEntity toEntity(ProductStatusModel productStatusModel){
        return ProductStatusEntity.builder()
                .name(productStatusModel.getName())
                .build();
    }

    public static ProductStatusModel toModel(ProductStatusEntity productStatusEntity) {
        return ProductStatusModel.builder()
                .id(productStatusEntity.getId())
                .name(productStatusEntity.getName())
                .build();
    }
}
