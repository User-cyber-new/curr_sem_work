package org.example.mebkuch.api.controller.reference_books;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.api.dto.reference_books.ProductStyleDto;
import org.example.mebkuch.application.usecase.reference_books.style.ProductStyleQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-style")
@RequiredArgsConstructor
@Slf4j
public class ProductStyleController {

    private final ProductStyleQueryUseCase productStyleQueryUseCase;

    @GetMapping
    public ResponseEntity<List<ProductStyleDto>> getAll() {
        List<ProductStyleDto> productStyleDtoList = productStyleQueryUseCase.getAll();
        return ResponseEntity.ok().body(productStyleDtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductStyleDto> getProductStyleById(@PathVariable Long id) {
        ProductStyleDto productStyleDto = productStyleQueryUseCase.getById(id);
        return ResponseEntity.ok().body(productStyleDto);
    }
}