package org.example.mebkuch.domain.service.eav;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.eav.AttributeModel;
import org.example.mebkuch.domain.repository.eav.IAttributeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttributeService {

    private final IAttributeRepository attributeRepository;

    public AttributeModel create(AttributeModel attribute) {

        if (attribute.getId() != null) {
            throw new IllegalArgumentException("New attribute must not have id");
        }

        if (attributeRepository.existsByName(attribute.getName())) {
            throw new IllegalStateException("Attribute with this name already exists");
        }

        return attributeRepository.save(attribute);
    }

    public AttributeModel update(AttributeModel attribute) {

        if (attribute.getId() == null) {
            throw new IllegalArgumentException("Attribute id is required for update");
        }

        // Проверка уникальности имени (если меняется)
        attributeRepository.findByName(attribute.getName())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(attribute.getId())) {
                        throw new IllegalStateException("Attribute name already in use");
                    }
                });

        return attributeRepository.update(attribute);
    }

    public boolean delete(Long id) {
        return attributeRepository.deleteById(id);
    }

    public AttributeModel getById(Long id) {
        return attributeRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Attribute not found"));
    }

    public List<AttributeModel> getAll() {
        return attributeRepository.findAll();
    }
}