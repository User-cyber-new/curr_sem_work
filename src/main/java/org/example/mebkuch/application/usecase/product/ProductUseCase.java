package org.example.mebkuch.application.usecase.product;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.product.ProductDto;
import org.example.mebkuch.api.mapper.ProductDtoModelMapper;
import org.example.mebkuch.domain.models.filter.ProductFilter;
import org.example.mebkuch.domain.models.product.ProductModel;
import org.example.mebkuch.domain.service.product.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductUseCase {

    private final ProductService productService;

    // =========================================================
    // SEARCH
    // =========================================================

    public Page<ProductDto> getProducts(ProductFilter productFilter, Pageable pageable) {
        Page<ProductModel> productModel = productService.getProducts(productFilter, pageable);
        return productModel.map(ProductDtoModelMapper::toDto);
    }

    // =========================================================
    // CRUD
    // =========================================================

    public ProductDto create(ProductDto dto) {

        if (dto.getId() != null) {
            throw new IllegalArgumentException("New product must not have id");
        }

        ProductModel saved = productService.create(
                ProductDtoModelMapper.toModel(dto)
        );

        return ProductDtoModelMapper.toDto(saved);
    }

//    public ProductDto update(ProductDto dto) {
//
//        if (dto.getId() == null) {
//            throw new IllegalArgumentException("Product id is required for update");
//        }
//
//        ProductModel updated = productService.update(
//                ProductDtoModelMapper.toModel(dto)
//        );
//
//        return ProductDtoModelMapper.toDto(updated);
//    }

    public ProductDto getById(Long id) {

        ProductModel model = productService.getById(id);

        return ProductDtoModelMapper.toDto(model);
    }

    public void delete(Long id) {
        productService.delete(id);
    }
}
