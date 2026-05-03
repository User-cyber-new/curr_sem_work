package org.example.mebkuch.api.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ProductFilter2 {

    private String name;

    private BigDecimal minPrice;

    private BigDecimal maxPrice;

    private BigDecimal minDiscount;
    private BigDecimal maxDiscount;

}