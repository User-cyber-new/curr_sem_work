package org.example.mebkuch.api.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductTypeDto {

    private Long id;
    private String name;
    private Boolean hasComponents;

}
