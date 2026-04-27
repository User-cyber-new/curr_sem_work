package org.example.mebkuch.domain.service.component;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.ComponentException;
import org.example.mebkuch.domain.models.component.ComponentCategoryModel;
import org.example.mebkuch.domain.repository.component.IComponentCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComponentCategoryService {
    private final IComponentCategoryRepository componentCategoryRepository;

    public ComponentCategoryModel createComponentCategoryModel(ComponentCategoryModel componentCategoryModel){
        if (componentCategoryRepository.findByName(componentCategoryModel.getName()).isPresent()){
            throw new ComponentException("такая категория уже существует");
        }

        return componentCategoryRepository.save(componentCategoryModel)
                .orElseThrow(() -> new ComponentException("ошибка при сохранении"));
    }

    public ComponentCategoryModel findById(Long id){
        return componentCategoryRepository.findById(id)
                .orElseThrow(() -> new ComponentException("ошибка при поиске"));
    }

    public ComponentCategoryModel updateNameById(Long id, String name){
        return componentCategoryRepository.updateNameById(id, name)
                .orElseThrow(() -> new ComponentException("ошибка при обновлении"));
    }

    public ComponentCategoryModel findByName(String name){
        return componentCategoryRepository.findByName(name)
                .orElseThrow(() -> new ComponentException("ошибка при поиске по имени"));
    }

    public List<ComponentCategoryModel> findAll(){
        return componentCategoryRepository.findAll();
    }

    public void deleteById(Long id){
        boolean isDeleted = componentCategoryRepository.deleteById(id);

        if (!isDeleted){
            throw new ComponentException("ошибка при удалении");
        }
    }

}
