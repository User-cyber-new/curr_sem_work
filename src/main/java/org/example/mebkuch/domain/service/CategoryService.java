package org.example.mebkuch.domain.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.domain.exception.CategoryException;
import org.example.mebkuch.domain.models.category.CategoryModel;
import org.example.mebkuch.domain.repository.category.ICategoryRepository;
import org.example.mebkuch.domain.repository.category.ICategoryTreeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.xml.catalog.CatalogException;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService {
    private final ICategoryRepository categoryRepository;
    private final ICategoryTreeRepository categoryTreeRepository;

    @Transactional
    public CategoryModel createCategoryWithoutChildren(CategoryModel categoryModel){

        if (categoryModel.getParentId()!=null){
            throw new CategoryException("категорию, которую вы хотите создать имеет родителя");
        }

        if (categoryRepository.findCategoryModelByName(categoryModel.getName()).isPresent()){
            throw new CatalogException("такая категория по названию уже существует");
        }
        CategoryModel categoryModelFromMemory = categoryRepository.saveCategoryParent(categoryModel);

        return categoryModelFromMemory;
    }

    @Transactional
    public CategoryModel createCategoryChildren(Long parentId, CategoryModel categoryModelChildren){
        CategoryModel categoryModelChildFromMemory = createCategoryChildrenInternal(parentId, categoryModelChildren);
        log.info("ID OPEN:  " + categoryModelChildFromMemory.getId());
        addCategoryToTree(parentId, categoryModelChildFromMemory.getId());

        return categoryModelChildFromMemory;
    }

    // Родитель - дети (depth = 1), но Потомок - поколение N (depth = N)
    public List<CategoryModel> getDescendantCategories(Long parentId, Integer depth){
        return categoryRepository.getDescendantCategories(parentId, depth);
    }

    public boolean deleteCategory(Long id){

        if (!categoryRepository.deleteCategory(id)){
            throw new CategoryException("Ошибка при удалении");
        }

        return true;
    }

    @Transactional
    public CategoryModel renameCategory(Long id, String name){
        return categoryRepository.updateNameById(id, name).orElseThrow(() -> new CategoryException("категория не найдена"));
    }

    private CategoryModel createCategoryChildrenInternal(Long parentId, CategoryModel categoryModelChildren){
        CategoryModel categoryModelParentFromMemory = categoryRepository
                .findById(parentId).orElseThrow(() -> new CategoryException("такой родительской категории не существует"));

        CategoryModel categoryModelChildrenFromMemory = categoryRepository
                .saveCategoryChild(categoryModelChildren, categoryModelParentFromMemory.getId());

        return categoryModelChildrenFromMemory;
    }

    private void addCategoryToTree(Long parentId, Long newChildId) {
        categoryTreeRepository.addCategoryToTree(parentId, newChildId);
    }
}
