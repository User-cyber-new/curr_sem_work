package org.example.mebkuch.api.controller.category;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.category.CategoryDto;
import org.example.mebkuch.application.usecase.category.CategoryQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    // озможно настрою пагинацию в дальнейшем (сколько товаров за раз может запрашиваться)
    private static final int LIMIT = 0;

    private final CategoryQueryUseCase categoryQueryUseCase;

    @GetMapping("/childs/{parent-id}")
    public ResponseEntity<List<CategoryDto>> getChildCategories(@PathVariable("parent-id") Long parentId){
        return ResponseEntity.ok(categoryQueryUseCase.geChildCategories(parentId, LIMIT));
    }

    @GetMapping("/descendants/{parent-id}")
    public ResponseEntity<List<CategoryDto>> getDescendantCategories(@PathVariable("parent-id") Long parentId){
        return ResponseEntity.ok(categoryQueryUseCase.getDescendantCategories(parentId, LIMIT));
    }
}