package org.example.mebkuch.domain.service.eav;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.eav.AttributeModel;
import org.example.mebkuch.domain.models.eav.AttributeValueModel;
import org.example.mebkuch.domain.repository.eav.IAttributeRepository;
import org.example.mebkuch.domain.repository.eav.IAttributeValueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttributeValueService {

    private final IAttributeValueRepository valueRepository;
    private final IAttributeRepository attributeRepository;

    // ================= CREATE =================

    public AttributeValueModel create(AttributeValueModel value) {

        if (value.getId() != null) {
            throw new IllegalArgumentException("New value must not have id");
        }

        AttributeModel attribute = getAttributeOrThrow(value.getAttributeId());

        validateValueByType(attribute, value);

        checkDuplicate(value);

        return valueRepository.save(value);
    }

    // ================= UPDATE =================

    public AttributeValueModel update(AttributeValueModel value) {

        if (value.getId() == null) {
            throw new IllegalArgumentException("Value id is required for update");
        }

        AttributeModel attribute = getAttributeOrThrow(value.getAttributeId());

        validateValueByType(attribute, value);

        return valueRepository.update(value);
    }

    // ================= DELETE =================

    public boolean delete(Long id) {
        return valueRepository.deleteById(id);
    }

    // ================= GET =================

    public List<AttributeValueModel> getByAttribute(Long attributeId) {
        return valueRepository.findByAttributeId(attributeId);
    }

    // ================= VALIDATION =================

    private AttributeModel getAttributeOrThrow(Long attributeId) {
        return attributeRepository.findById(attributeId)
                .orElseThrow(() -> new IllegalStateException("Attribute not found"));
    }


    private void validateValueByType(AttributeModel attribute, AttributeValueModel value) {

        int count = 0;

        if (value.getValueText() != null) count++;
        if (value.getValueNumber() != null) count++;
        if (value.getValueBoolean() != null) count++;

        if (count != 1) {
            throw new IllegalStateException("Exactly one value must be set");
        }

        switch (attribute.getType()) {

            case TEXT -> {
                if (value.getValueText() == null) {
                    throw new IllegalStateException("Expected TEXT value");
                }
            }

            case NUMBER -> {
                if (value.getValueNumber() == null) {
                    throw new IllegalStateException("Expected NUMBER value");
                }
            }

            case BOOLEAN -> {
                if (value.getValueBoolean() == null) {
                    throw new IllegalStateException("Expected BOOLEAN value");
                }
            }
        }
    }


    private void checkDuplicate(AttributeValueModel value) {

        Long attrId = value.getAttributeId();

        if (value.getValueText() != null &&
                valueRepository.existsByAttributeIdAndValueText(attrId, value.getValueText())) {
            throw new IllegalStateException("Duplicate text value");
        }

        if (value.getValueNumber() != null &&
                valueRepository.existsByAttributeIdAndValueNumber(attrId, value.getValueNumber())) {
            throw new IllegalStateException("Duplicate number value");
        }

        if (value.getValueBoolean() != null &&
                valueRepository.existsByAttributeIdAndValueBoolean(attrId, value.getValueBoolean())) {
            throw new IllegalStateException("Duplicate boolean value");
        }
    }
}