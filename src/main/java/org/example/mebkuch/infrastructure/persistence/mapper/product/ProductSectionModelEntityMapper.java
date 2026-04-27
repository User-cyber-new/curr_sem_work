package org.example.mebkuch.infrastructure.persistence.mapper.product;

import org.example.mebkuch.domain.models.product.ProductSectionModel;
import org.example.mebkuch.infrastructure.persistence.entities.products.ProductSectionEntity;

public class ProductSectionModelEntityMapper {

    public static ProductSectionEntity toEntity(ProductSectionModel productSectionModel){
        return ProductSectionEntity.builder()
                .name(productSectionModel.getName())
                .build();
    }

    public static ProductSectionModel toModel(ProductSectionEntity productSectionEntity){
        return ProductSectionModel.builder()
                .id(productSectionEntity.getId())
                .name(productSectionEntity.getName())
                .build();
    }
}
