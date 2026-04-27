package org.example.mebkuch.api.controller;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.ComponentCategoryDto;
import org.example.mebkuch.application.usecase.component.component_category.ComponentCategoryCommandUseCase;
import org.example.mebkuch.application.usecase.component.component_category.ComponentCategoryQueryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/component-category")
@RequiredArgsConstructor
public class ComponentCategoryController {

    private final ComponentCategoryQueryUseCase componentCategoryQueryUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<ComponentCategoryDto> getComponentCategory(@PathVariable Long id){
        ComponentCategoryDto componentCategoryDto = componentCategoryQueryUseCase.getById(id);

        return ResponseEntity.ok().body(componentCategoryDto);
    }

    @GetMapping
    public ResponseEntity<List<ComponentCategoryDto>> getAllComponentCategory(){

        List<ComponentCategoryDto> componentCategoryDtos = componentCategoryQueryUseCase.getAll();

        return ResponseEntity.ok().body(componentCategoryDtos);
    }



}