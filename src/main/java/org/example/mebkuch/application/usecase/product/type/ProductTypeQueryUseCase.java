package org.example.mebkuch.application.usecase.product.type;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.ProductTypeDto;
import org.example.mebkuch.domain.models.product.ProductTypeModel;
import org.example.mebkuch.domain.service.product.ProductTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductTypeQueryUseCase {

    private final ProductTypeService productTypeService;

    public ProductTypeDto getById(Long id) {
        return mapToDto(productTypeService.getById(id));
    }

    public List<ProductTypeDto> getAll() {
        return productTypeService.getAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private ProductTypeDto mapToDto(ProductTypeModel model) {
        return ProductTypeDto.builder()
                .id(model.getId())
                .name(model.getName())
                .build();
    }
}