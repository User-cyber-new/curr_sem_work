package org.example.mebkuch.application.usecase.reference_books.section;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.reference_books.ProductSectionDto;
import org.example.mebkuch.domain.models.product.ProductSectionModel;
import org.example.mebkuch.domain.service.reference_books.ProductSectionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductSectionQueryUseCase {

    private final ProductSectionService productSectionService;


    public ProductSectionDto getById(Long id) {
        ProductSectionModel model = productSectionService.getById(id);
        return mapToDto(model);
    }


    public List<ProductSectionDto> getAll() {
        return productSectionService.getAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }


    private ProductSectionDto mapToDto(ProductSectionModel model) {
        return ProductSectionDto.builder()
                .id(model.getId())
                .name(model.getName())
                .build();
    }
}