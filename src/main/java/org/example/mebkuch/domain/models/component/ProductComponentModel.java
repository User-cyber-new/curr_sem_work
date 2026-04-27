package org.example.mebkuch.domain.models.component;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductComponentModel {
    private Long productId;
    private Long componentId;

    private Long quantity;
}