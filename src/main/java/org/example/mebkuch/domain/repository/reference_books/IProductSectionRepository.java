package org.example.mebkuch.domain.repository.reference_books;


import org.example.mebkuch.domain.models.product.ProductSectionModel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductSectionRepository {

    ProductSectionModel save(ProductSectionModel productSectionModel);

    Optional<ProductSectionModel> findById(Long id);

    Optional<ProductSectionModel> findByName(String name);

    List<ProductSectionModel> findAll();

    boolean deleteById(Long id);

    Optional<ProductSectionModel> updateNameById(Long id, String name);
}