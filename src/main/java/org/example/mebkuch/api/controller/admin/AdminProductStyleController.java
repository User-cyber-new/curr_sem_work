package org.example.mebkuch.api.controller.admin;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.ProductStyleDto;
import org.example.mebkuch.application.usecase.product.style.ProductStyleCommandUseCase;
import org.example.mebkuch.application.usecase.product.style.ProductStyleQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/product-style")
@RequiredArgsConstructor
public class AdminProductStyleController {

    private final ProductStyleCommandUseCase commandUseCase;
    private final ProductStyleQueryUseCase queryUseCase;


    @PostMapping
    public ResponseEntity<ProductStyleDto> create(@RequestBody ProductStyleDto dto) {

        ProductStyleDto productStyleDto = commandUseCase.create(dto);

        return ResponseEntity.ok().body(productStyleDto);
    }


    @PatchMapping("/{id}/name")
    public ResponseEntity<ProductStyleDto> updateName(
            @PathVariable Long id,
            @RequestParam String name
    ) {
        ProductStyleDto productStyleDto = commandUseCase.update(id, name);
        return ResponseEntity.ok().body(productStyleDto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commandUseCase.delete(id);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductStyleDto> getById(@PathVariable Long id) {

        ProductStyleDto productStyleDto = queryUseCase.getById(id);

        return ResponseEntity.ok().body(productStyleDto);
    }


    @GetMapping
    public ResponseEntity<List<ProductStyleDto>> getAll() {

        List<ProductStyleDto> productStyleDtos = queryUseCase.getAll();

        return ResponseEntity.ok().body(productStyleDtos);
    }
}