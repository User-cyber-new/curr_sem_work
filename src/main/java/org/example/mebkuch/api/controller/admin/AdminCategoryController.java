package org.example.mebkuch.api.controller.admin;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.category.CategoryDto;
import org.example.mebkuch.application.usecase.category.CategoryCommandUseCase;
import org.example.mebkuch.application.usecase.category.CategoryQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryCommandUseCase categoryCommandUseCase;
    private final CategoryQueryUseCase categoryQueryUseCase;

    private final static int LIMIT = 0;

    @PostMapping("/parent")
    public ResponseEntity<CategoryDto> createParentCategory(@RequestBody CategoryDto categoryDto){
        return ResponseEntity.ok(categoryCommandUseCase.createParentCategory(categoryDto));
    }

    @PostMapping("/{parent-id}/child")
    public ResponseEntity<CategoryDto> createChildCategory(@PathVariable("parent-id") Long parentId,
                                                           @RequestBody CategoryDto categoryDto){
        return ResponseEntity.ok(categoryCommandUseCase.createChildCategory(parentId, categoryDto));
    }

    @PatchMapping("/{category-id}/name")
    public ResponseEntity<CategoryDto> renameCategory(@PathVariable("category-id") Long id,
                                                      @RequestParam("name") String name){
        return ResponseEntity.ok(categoryCommandUseCase.renameCategory(id, name));
    }

    @DeleteMapping("/{category-id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("category-id") Long id){
        categoryCommandUseCase.deleteCategory(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/childs/{parent-id}")
    public ResponseEntity<List<CategoryDto>> getChildCategories(@PathVariable("parent-id") Long parentId){
        return ResponseEntity.ok(categoryQueryUseCase.geChildCategories(parentId, LIMIT));
    }

    @GetMapping("/descendants/{parent-id}")
    public ResponseEntity<List<CategoryDto>> getDescendantCategories(@PathVariable("parent-id") Long parentId){
        return ResponseEntity.ok(categoryQueryUseCase.geChildCategories(parentId, LIMIT));
    }
}