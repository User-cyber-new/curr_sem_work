package org.example.mebkuch.domain.repository.product;

import org.example.mebkuch.domain.models.product.ProductTypeModel;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductTypeRepository {
    ProductTypeModel save(ProductTypeModel model);

    Optional<ProductTypeModel> findById(Long id);

    Optional<ProductTypeModel> findByName(String name);

    List<ProductTypeModel> findAll();

    Optional<ProductTypeModel> updateNameById(String name, Long id);

    boolean deleteById(Long id);
}
