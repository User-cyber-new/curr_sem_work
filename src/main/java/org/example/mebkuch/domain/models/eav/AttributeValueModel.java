package org.example.mebkuch.domain.models.eav;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class AttributeValueModel {

    @EqualsAndHashCode.Include
    private Long id;

    private Long attributeId;

    private String valueText;

    private BigDecimal valueNumber;

    private Boolean valueBoolean;

    /**
     * Удобный геттер "универсального значения"
     */
    public Object getValue() {
        if (valueText != null) return valueText;
        if (valueNumber != null) return valueNumber;
        if (valueBoolean != null) return valueBoolean;
        return null;
    }


    public void validate() {
        int count = 0;

        if (valueText != null) count++;
        if (valueNumber != null) count++;
        if (valueBoolean != null) count++;

        if (count != 1) {
            throw new IllegalStateException("Exactly one value must be set");
        }
    }

}