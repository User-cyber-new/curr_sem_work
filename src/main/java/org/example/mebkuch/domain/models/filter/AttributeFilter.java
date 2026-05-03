package org.example.mebkuch.domain.models.filter;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AttributeFilter {

    private Long attributeId;

    // одно из значений
    private String valueText;
    private BigDecimal valueNumber;
    private Boolean valueBoolean;

    // для диапазонов (например цена, ширина и т.д.)
    private BigDecimal minValue;
    private BigDecimal maxValue;
}
