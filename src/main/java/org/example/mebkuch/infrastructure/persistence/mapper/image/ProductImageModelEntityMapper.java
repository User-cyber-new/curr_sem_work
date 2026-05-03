package org.example.mebkuch.infrastructure.persistence.mapper.image;

import org.example.mebkuch.domain.models.image.ProductImageModel;
import org.example.mebkuch.infrastructure.persistence.entities.image.ProductImageEntity;

public class ProductImageModelEntityMapper {

    public static ProductImageModel toModel(ProductImageEntity entity) {
        return ProductImageModel.builder()
                .id(entity.getId())
                .productId(entity.getProduct().getId())
                .imagePath(entity.getImagePath())
                .isMain(entity.getIsMain())
                .sortOrder(entity.getSortOrder())
                .build();
    }
}
