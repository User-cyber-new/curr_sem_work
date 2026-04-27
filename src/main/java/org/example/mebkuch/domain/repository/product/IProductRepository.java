package org.example.mebkuch.domain.repository.product;

import org.example.mebkuch.domain.models.product.ProductModel;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IProductRepository {
    Optional<ProductModel> findById(Long id);
}
