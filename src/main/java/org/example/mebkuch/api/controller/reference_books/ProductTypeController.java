package org.example.mebkuch.api.controller.reference_books;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.api.dto.reference_books.ProductTypeDto;
import org.example.mebkuch.application.usecase.reference_books.type.ProductTypeQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-type")
@RequiredArgsConstructor
@Slf4j
public class ProductTypeController {

    private final ProductTypeQueryUseCase productTypeQueryUseCase;

    @GetMapping
    public ResponseEntity<List<ProductTypeDto>> getAll() {

        List<ProductTypeDto> productTypeDtoList = productTypeQueryUseCase.getAll();

        return ResponseEntity.ok().body(productTypeDtoList);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductTypeDto> getById(@PathVariable Long id) {

        ProductTypeDto productTypeDto = productTypeQueryUseCase.getById(id);

        return ResponseEntity.ok().body(productTypeDto);
    }
}