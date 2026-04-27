package org.example.mebkuch.infrastructure.persistence.entities.products;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"sections"})
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "min_price", nullable = false)
    private BigDecimal minPrice;

    @Column(name = "discount")
    private BigDecimal discount;

    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt;

    // ===== связи =====

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(name = "product_type_id", nullable = false)
    private Long productTypeId;

    @Column(name = "status_id", nullable = false)
    private Long statusId;

    @Column(name = "style_id")
    private Long styleId;

    @Builder.Default
    @ManyToMany
    @JoinTable(
            name = "product_to_section",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "section_id")
    )
    private Set<ProductSectionEntity> sections = new HashSet<>();
}