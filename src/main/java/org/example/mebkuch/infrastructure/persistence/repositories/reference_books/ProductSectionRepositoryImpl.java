package org.example.mebkuch.infrastructure.persistence.repositories.reference_books;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.ProductSectionException;
import org.example.mebkuch.domain.models.product.ProductSectionModel;
import org.example.mebkuch.domain.repository.reference_books.IProductSectionRepository;
import org.example.mebkuch.infrastructure.persistence.entities.reference_books.ProductSectionEntity;
import org.example.mebkuch.infrastructure.persistence.mapper.reference_books.ProductSectionModelEntityMapper;
import org.example.mebkuch.infrastructure.persistence.repositories.datajpa.product.ProductSectionRepositoryJpa;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
@Primary
public class ProductSectionRepositoryImpl implements IProductSectionRepository {

    private final ProductSectionRepositoryJpa productSectionRepositoryJpa;

    @Override
    @Transactional
    public ProductSectionModel save(ProductSectionModel productSectionModel) {
        ProductSectionEntity productSectionEntity = productSectionRepositoryJpa.save(ProductSectionModelEntityMapper.toEntity(productSectionModel));

        return ProductSectionModelEntityMapper.toModel(productSectionEntity);
    }

    @Override
    public Optional<ProductSectionModel> findById(Long id) {
        ProductSectionEntity productSectionEntity = productSectionRepositoryJpa.findById(id)
                .orElseThrow(() -> new ProductSectionException("данной секции по такому id не существует"));

        return Optional.of(ProductSectionModelEntityMapper.toModel(productSectionEntity));
    }

    @Override
    public Optional<ProductSectionModel> findByName(String name) {
        Optional<ProductSectionEntity> productSectionEntityOptional = productSectionRepositoryJpa.findByName(name);

        if (productSectionEntityOptional.isEmpty()){
            return Optional.empty();
        }

        return Optional.of(ProductSectionModelEntityMapper.toModel(productSectionEntityOptional.get()));
    }

    @Override
    public List<ProductSectionModel> findAll() {
        List<ProductSectionEntity> productSectionEntities = productSectionRepositoryJpa.findAll();

        return productSectionEntities.stream().map(ProductSectionModelEntityMapper::toModel).toList();
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        return productSectionRepositoryJpa.deleteByIdReturnCount(id) > 0;
    }

    @Override
    @Transactional
    public Optional<ProductSectionModel> updateNameById(Long id, String name) {
        ProductSectionEntity productSectionEntity = productSectionRepositoryJpa
                .findById(id)
                .orElseThrow(() -> new ProductSectionException("данная секция не найдена по этому id"));

        productSectionEntity.setName(name);

        return Optional.of(ProductSectionModelEntityMapper.toModel(productSectionEntity));
    }
}
