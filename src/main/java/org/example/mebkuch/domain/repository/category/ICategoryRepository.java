package org.example.mebkuch.domain.repository.category;

import org.example.mebkuch.domain.models.category.CategoryModel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICategoryRepository {
    CategoryModel saveCategoryParent(CategoryModel categoryModelParent);
    CategoryModel saveCategoryChild(CategoryModel categoryModelChildren, Long parentId);
    Optional<CategoryModel> findCategoryModelByName(String name);
    List<CategoryModel> getDescendantCategories(Long parentId, Integer depth);
    Optional<CategoryModel> findById(Long id);
    Optional<CategoryModel> updateNameById(Long id, String name);
    boolean deleteCategory(Long id);
}