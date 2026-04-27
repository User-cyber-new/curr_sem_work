package org.example.mebkuch.infrastructure.persistence.entities.products;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "product_style")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class ProductStyleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    @Column(name = "name", unique = true, length = 50)
    @ToString.Include
    private String name;
}