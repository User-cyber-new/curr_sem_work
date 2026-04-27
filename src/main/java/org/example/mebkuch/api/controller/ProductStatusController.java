package org.example.mebkuch.api.controller;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.ProductStatusDto;
import org.example.mebkuch.application.usecase.product.status.ProductStatusQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/product-status")
public class ProductStatusController {

    private final ProductStatusQueryUseCase productStatusQueryUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<ProductStatusDto> getById(@PathVariable Long id) {

        ProductStatusDto productStatusDto = productStatusQueryUseCase.getById(id);

        return ResponseEntity.ok().body(productStatusDto);
    }

    @GetMapping
    public ResponseEntity<List<ProductStatusDto>> getAll() {

        List<ProductStatusDto> productStatusDtos = productStatusQueryUseCase.getAll();

        return ResponseEntity.ok().body(productStatusDtos);
    }
}
