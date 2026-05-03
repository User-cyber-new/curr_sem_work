package org.example.mebkuch.api.controller.admin.reference_books;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.reference_books.ProductSectionDto;
import org.example.mebkuch.application.usecase.reference_books.section.ProductSectionCommandUseCase;
import org.example.mebkuch.application.usecase.reference_books.section.ProductSectionQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/product-section")
@RequiredArgsConstructor
public class AdminProductSectionController {
    private final ProductSectionQueryUseCase productSectionQueryUseCase;
    private final ProductSectionCommandUseCase productSectionCommandUseCase;

    @PostMapping
    public ResponseEntity<ProductSectionDto> create(@RequestBody ProductSectionDto dto) {
        ProductSectionDto productSectionDto = productSectionCommandUseCase.createProductSection(dto);

        return ResponseEntity.ok().body(productSectionDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductSectionDto> update(@PathVariable Long id,
                                                    @RequestParam String name) {
        ProductSectionDto productSectionDto = productSectionCommandUseCase.updateProductSection(id, name);

        return ResponseEntity.ok().body(productSectionDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productSectionCommandUseCase.deleteProductSection(id);
        return ResponseEntity.ok().build();
    }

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
