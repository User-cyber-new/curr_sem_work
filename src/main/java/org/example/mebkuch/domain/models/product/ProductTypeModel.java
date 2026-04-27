package org.example.mebkuch.domain.models.product;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductTypeModel {

    private Long id;
    private String name;
    private Boolean hasComponents;

}