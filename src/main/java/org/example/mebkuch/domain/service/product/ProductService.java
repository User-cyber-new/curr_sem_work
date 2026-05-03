package org.example.mebkuch.domain.service.product;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.filter.ProductFilter;
import org.example.mebkuch.domain.models.product.ProductModel;
import org.example.mebkuch.domain.repository.eav.IProductAttributeFilterRepository;
import org.example.mebkuch.domain.repository.product.IProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Set;


@Service
@RequiredArgsConstructor
public class ProductService {

    private final IProductRepository productRepository;
    private final IProductAttributeFilterRepository attributeFilterRepository;

    // ================= SEARCH =================

    public Page<ProductModel> getProducts(ProductFilter productFilter, Pageable pageable){

        int maxSize = 50;

        Pageable safePageable = PageRequest.of(
                pageable.getPageNumber(),
                Math.min(pageable.getPageSize(), maxSize),
                pageable.getSort().isUnsorted() || pageable.getSort().isEmpty()
                        ? Sort.by("id").descending()
                        : pageable.getSort()
        );

        // если нет EAV фильтра — обычный поиск
        if (productFilter.getAttributes() == null || productFilter.getAttributes().isEmpty()) {
            return productRepository.getProductsByFilter(productFilter, safePageable);
        }

        // 1. получаем product_ids по EAV
        Set<Long> productIds = attributeFilterRepository
                .findProductIdsByAttributes(productFilter.getAttributes());

        // если ничего не найдено — сразу пустая страница
        if (productIds.isEmpty()) {
            return Page.empty(safePageable);
        }

        // 2. применяем основной фильтр + IDs
        return productRepository.findByIds(productIds, productFilter, safePageable);
    }

    // ================= CRUD =================

    public ProductModel create(ProductModel product) {

        if (product.getId() != null) {
            throw new IllegalArgumentException("New product must not have id");
        }

        validateProduct(product);

        return productRepository.save(product).get();
    }

    public ProductModel update(ProductModel product) {
        return null;
    }

    public boolean delete(Long id) {

        if (!productRepository.existsById(id)) {
            return false;
        }

        return productRepository.deleteById(id);
    }

    public ProductModel getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Product not found"));
    }

    // ================= VALIDATION =================

    private void validateProduct(ProductModel product) {

        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalStateException("Product name is required");
        }

        if (product.getMinPrice() == null) {
            throw new IllegalStateException("Product price is required");
        }

        if (product.getCategoryId() == null) {
            throw new IllegalStateException("Category is required");
        }

        if (product.getProductTypeId() == null) {
            throw new IllegalStateException("Product type is required");
        }

        if (product.getProductStatusId() == null) {
            throw new IllegalStateException("Product status is required");
        }
    }
}
