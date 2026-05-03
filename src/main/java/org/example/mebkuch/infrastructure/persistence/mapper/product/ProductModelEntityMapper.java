package org.example.mebkuch.infrastructure.persistence.mapper.product;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.product.ProductModel;
import org.example.mebkuch.infrastructure.persistence.entities.products.ProductEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductModelEntityMapper {

    public static ProductModel toModel(ProductEntity entity) {

        return ProductModel.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .minPrice(entity.getMinPrice())
                .discount(entity.getDiscount())
                .createdAt(entity.getCreatedAt())

                .categoryId(entity.getСategoryEntity().getId())
                .productTypeId(entity.getProductTypeEntity().getId())
                .productStatusId(entity.getProductStatusEntity().getId())
                .productStyleId(entity.getProductStyleEntity() != null
                        ? entity.getProductStyleEntity().getId()
                        : null)

                // 🖼 images
                .images(entity.getImages().stream()
                        .map(image -> image.getId())
                        .toList())

                // 🔗 components
                .components(entity.getComponents().stream()
                        .map(pc -> pc.getId().getComponentId())
                        .toList())

                .build();
    }

    public static ProductEntity toEntity(ProductModel model) {
        return ProductEntity.builder()
                .id(model.getId())
                .name(model.getName())
                .description(model.getDescription())
                .minPrice(model.getMinPrice())
                .discount(model.getDiscount())
                .createdAt(model.getCreatedAt())
                .build();
    }
}