package org.example.mebkuch.application.usecase.category;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.category.CategoryDto;
import org.example.mebkuch.domain.models.category.CategoryModel;
import org.example.mebkuch.domain.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryQueryUseCase {
    private final CategoryService categoryService;

    private final static int CHILDREN_DEPTH = 1;
    private final static int ALL_DESCENDANT_DEPTH = Integer.MAX_VALUE;

    // получить вложенные категории какой-то категории
    public List<CategoryDto> geChildCategories(Long parentCategoryId, int limit){
        List<CategoryModel> categoryModelList = categoryService.getDescendantCategories(parentCategoryId, CHILDREN_DEPTH);

        return categoryModelList.stream()
                .map(categoryModel -> {
                    return CategoryDto.builder()
                            .id(categoryModel.getId())
                            .name(categoryModel.getName())
                            .parentId(categoryModel.getParentId())
                            .build();
                })
                .toList();
    }

    // получить все потомки категории
    public List<CategoryDto> getDescendantCategories(Long parentCategoryId, int limit){
        List<CategoryModel> categoryModelList = categoryService.getDescendantCategories(parentCategoryId, ALL_DESCENDANT_DEPTH);

        return categoryModelList.stream()
                .map(categoryModel -> {
                    return CategoryDto.builder()
                            .id(categoryModel.getId())
                            .name(categoryModel.getName())
                            .parentId(categoryModel.getParentId())
                            .build();
                })
                .toList();
    }
}
