package org.example.mebkuch.domain.service.product;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.domain.exception.ProductException;
import org.example.mebkuch.domain.exception.ProductTypeException;
import org.example.mebkuch.domain.models.filter.ProductFilter;
import org.example.mebkuch.domain.models.product.ProductExtraFieldsModel;
import org.example.mebkuch.domain.models.product.ProductModel;
import org.example.mebkuch.domain.models.reference_book.ProductTypeModel;
import org.example.mebkuch.domain.repository.eav.IProductAttributeFilterRepository;
import org.example.mebkuch.domain.repository.product.IProductRepository;
import org.example.mebkuch.domain.repository.reference_books.IProductTypeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;


@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final IProductRepository productRepository;
    private final IProductAttributeFilterRepository attributeFilterRepository;
    private final IProductTypeRepository productTypeRepository;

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
        if (productFilter.getAttributes() == null
                || productFilter.getAttributes().isEmpty()
                || productFilter.getAttributes().stream().anyMatch(attributeFilter
                -> attributeFilter.getValueText()==null &&
                attributeFilter.getValueBoolean()==null &&
                attributeFilter.getValueNumber()==null) ) {
            return productRepository.getProductsByFilter(productFilter, safePageable);
        }

        // 1. получаем product_ids по EAV
        Set<Long> productIds = attributeFilterRepository
                .findProductIdsByAttributes(productFilter.getAttributes());

        // если ничего не найдено — сразу пустая страница
        if (productIds.isEmpty()) {
            log.info("id продуктов: + " + productIds.toString());
            return Page.empty(safePageable);
        }

        // 2. применяем основной фильтр + IDs
        return productRepository.findByIds(productIds, productFilter, safePageable);
    }

    public ProductModel addExtraFields(Long productId, ProductExtraFieldsModel productExtraFieldsModel){

        ProductModel productModel = productRepository.findById(productId)
                .orElseThrow(() -> new ProductException("продукт с таким id е найден"));

        ProductTypeModel productTypeModel = productTypeRepository.findById(productModel.getProductTypeId())
                .orElseThrow(() -> new ProductTypeException("тип такого продукта не существует"));

        if( (productExtraFieldsModel.getComponents()==null || productExtraFieldsModel.getComponents().isEmpty() )
                && productTypeModel.getHasComponents()){
            throw new ProductException("для такого типа нельзя добавлять компоненты");
        }

        ProductModel productModel1 = productRepository.update(productId, productExtraFieldsModel)
                .orElseThrow(() -> new ProductException("проблемы с добавлением лполнительных полей"));

        log.info(productModel1.toString());

        return productModel1;
    }

    // ================= CRUD =================

    public ProductModel create(ProductModel product) {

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
                .orElseThrow(() -> new ProductException("Product not found"));
    }

    // ================= VALIDATION =================

    private void validateProduct(ProductModel product) {
        if (product.getName() == null || product.getName().isBlank()) {
            throw new ProductException("Название товара обязательно");
        }
        if (product.getMinPrice() == null) {
            throw new ProductException("Цена товара обязательна");
        }
        if (product.getCategoryId() == null) {
            throw new ProductException("Категория обязательна");
        }

        ProductTypeModel productTypeModel = productTypeRepository
                .findById(product.getProductTypeId())
                .orElseThrow(() -> new ProductTypeException("Типа товара с id " + product.getProductTypeId() + " не существует"));
        if (productTypeModel.getHasComponents() && (product.getComponents() == null || product.getComponents().isEmpty())) {
            throw new ProductException("Для данного типа товара компоненты обязательны");
        }

        if (product.getProductStatusId() == null) {
            throw new ProductException("Статус товара обязателен");
        }

        if (product.getMinPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProductException("Цена товара должна быть больше нуля");
        }

        if (product.getDiscount() != null) {
            BigDecimal discount = product.getDiscount();
            if (discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(new BigDecimal("100")) > 0) {
                throw new ProductException("Скидка должна быть от 0 до 100");
            }
        }

        if (product.getCreatedAt() != null && product.getCreatedAt().isAfter(LocalDate.now())) {
            throw new ProductException("Дата создания не может быть в будущем");
        }

        if (product.getSectionIds() == null) {
            throw new ProductException("Список идентификаторов разделов не может быть пустым");
        }

        if (product.getProductStyleId() != null && product.getProductStyleId() <= 0) {
            throw new ProductException("Идентификатор стиля товара должен быть положительным");
        }
    }
}
