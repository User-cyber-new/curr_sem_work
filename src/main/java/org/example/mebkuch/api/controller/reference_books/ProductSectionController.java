package org.example.mebkuch.api.controller.reference_books;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.api.dto.reference_books.ProductSectionDto;
import org.example.mebkuch.application.usecase.reference_books.section.ProductSectionQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/product-section")
@RequiredArgsConstructor
@Slf4j
public class ProductSectionController {
    private final ProductSectionQueryUseCase productSectionQueryUseCase;

    @GetMapping
    public ResponseEntity<List<ProductSectionDto>> getAll() {
        List<ProductSectionDto> productSectionDtoList = productSectionQueryUseCase.getAll();
        return ResponseEntity.ok().body(productSectionDtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductSectionDto> getProductSectionById(@PathVariable Long id){
        ProductSectionDto productSectionDto = productSectionQueryUseCase.getById(id);

        return ResponseEntity.ok().body(productSectionDto);
    }
}
