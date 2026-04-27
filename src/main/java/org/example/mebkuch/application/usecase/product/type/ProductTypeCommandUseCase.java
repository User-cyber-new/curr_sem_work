package org.example.mebkuch.application.usecase.product.type;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.ProductTypeDto;
import org.example.mebkuch.domain.models.product.ProductTypeModel;
import org.example.mebkuch.domain.service.product.ProductTypeService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductTypeCommandUseCase {

    private final ProductTypeService productTypeService;

    public ProductTypeDto create(ProductTypeDto dto) {

        ProductTypeModel model = ProductTypeModel.builder()
                .name(dto.getName())
                .build();

        ProductTypeModel saved = productTypeService.create(model);

        return mapToDto(saved);
    }

    public ProductTypeDto update(Long id, String newName) {

        ProductTypeModel updated = productTypeService.update(id, newName);

        return mapToDto(updated);
    }

    public void delete(Long id) {
        productTypeService.delete(id);
    }

    private ProductTypeDto mapToDto(ProductTypeModel model) {
        return ProductTypeDto.builder()
                .id(model.getId())
                .name(model.getName())
                .build();
    }
}