package org.example.mebkuch.infrastructure.persistence.repositories.product;


import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.filter.ComponentFilter;
import org.example.mebkuch.domain.models.filter.ProductFilter;
import org.example.mebkuch.domain.models.product.ProductModel;
import org.example.mebkuch.domain.repository.product.IProductRepository;
import org.example.mebkuch.infrastructure.persistence.entities.component.ComponentEntity;
import org.example.mebkuch.infrastructure.persistence.entities.component.ProductComponentEntity;
import org.example.mebkuch.infrastructure.persistence.entities.products.ProductEntity;
import org.example.mebkuch.infrastructure.persistence.mapper.product.ProductModelEntityMapper;
import org.example.mebkuch.infrastructure.persistence.repositories.datajpa.product.ProductRepositoryJpa;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

// Дописать репозиторий для самого ProductRepository + отдельно репозитории для связей
//        ProductComponentRepository
//        ProductImageRepository
//        ProductAttributeRepository
//        ProductSubProductRepository

// для новых созданных сущностей также добавить репозитории для CRUD

// проверить все сущности + модели

@Repository
@RequiredArgsConstructor
@Primary
public class ProductRepositoryImpl implements IProductRepository {

    private final ProductRepositoryJpa productRepositoryJpa;

    @Override
    public Optional<ProductModel> findById(Long id) {
        return productRepositoryJpa.findById(id)
                .map(ProductModelEntityMapper::toModel);
    }

    @Override
    public Optional<ProductModel> save(ProductModel productModel) {
        ProductEntity entity = ProductModelEntityMapper.toEntity(productModel);
        ProductEntity saved = productRepositoryJpa.save(entity);
        return Optional.of(ProductModelEntityMapper.toModel(saved));
    }

    @Override
    public boolean deleteById(Long id) {
        if (!productRepositoryJpa.existsById(id)) {
            return false;
        }
        productRepositoryJpa.deleteById(id);
        return true;
    }



    @Override
    public boolean existsById(Long id) {
        return productRepositoryJpa.existsById(id);
    }

    @Override
    public Page<ProductModel> getProductsByFilter(ProductFilter filter, Pageable pageable) {
        Specification<ProductEntity> spec = getFullSpecification(filter);

        return productRepositoryJpa.findAll(spec, pageable)
                .map(ProductModelEntityMapper::toModel);
    }

    @Override
    public Page<ProductModel> findByIds(Set<Long> ids, ProductFilter filter, Pageable pageable) {

        if (ids == null || ids.isEmpty()) {
            return Page.empty(pageable);
        }

        Specification<ProductEntity> spec = Specification
                .where((root, query, cb) -> root.get("id").in(ids));

        spec = spec.and(getFullSpecification(filter));

        return productRepositoryJpa.findAll(spec, pageable)
                .map(ProductModelEntityMapper::toModel);
    }

    private Specification<ProductEntity> getFullSpecification(ProductFilter filter) {

        Specification<ProductEntity> spec = Specification.unrestricted();

        //  name
        if (filter.getName() != null && !filter.getName().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")),
                            "%" + filter.getName().toLowerCase() + "%"));
        }

        //  price
        if (filter.getMinPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("minPrice"), filter.getMinPrice()));
        }

        if (filter.getMaxPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("minPrice"), filter.getMaxPrice()));
        }

        //  discount
        if (filter.getMinDiscount() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("discount"), filter.getMinDiscount()));
        }

        if (filter.getMaxDiscount() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("discount"), filter.getMaxDiscount()));
        }

        //  createdAt
        if (filter.getCreatedAt() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("createdAt"), filter.getCreatedAt()));
        }

        //  category
        if (filter.getCategoryId() != null && !filter.getCategoryId().isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    root.get("сategoryEntity").get("id").in(filter.getCategoryId()));
        }

        //  productType
        if (filter.getProductTypeId() != null && !filter.getProductTypeId().isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    root.get("productTypeEntity").get("id").in(filter.getProductTypeId()));
        }

        //  status
        if (filter.getProductStatusId() != null && !filter.getProductStatusId().isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    root.get("productStatusEntity").get("id").in(filter.getProductStatusId()));
        }

        //  style
        if (filter.getProductStyleId() != null && !filter.getProductStyleId().isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    root.get("productStyleEntity").get("id").in(filter.getProductStyleId()));
        }

        //  COMPONENT FILTER (через join)
        if (filter.getComponentFilter() != null) {

            spec = spec.and((root, query, cb) -> {

                query.distinct(true);

                Join<ProductEntity, ProductComponentEntity> pc =
                        root.join("components", JoinType.INNER);

                Join<ProductComponentEntity, ComponentEntity> component =
                        pc.join("component", JoinType.INNER);

                List<Predicate> predicates = new ArrayList<>();

                ComponentFilter cf = filter.getComponentFilter();

                if (cf.getName() != null && !cf.getName().isBlank()) {
                    predicates.add(cb.like(
                            cb.lower(component.get("name")),
                            "%" + cf.getName().toLowerCase() + "%"
                    ));
                }

                if (cf.getMaterial() != null) {
                    predicates.add(cb.equal(component.get("material"), cf.getMaterial()));
                }

                if (cf.getCountry() != null) {
                    predicates.add(cb.equal(component.get("country"), cf.getCountry()));
                }

                if (cf.getBeginCost() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(
                            component.get("cost"), cf.getBeginCost()
                    ));
                }

                if (cf.getEndCost() != null) {
                    predicates.add(cb.lessThanOrEqualTo(
                            component.get("cost"), cf.getEndCost()
                    ));
                }

                return cb.and(predicates.toArray(new Predicate[0]));
            });
        }

        return spec;
    }

}
