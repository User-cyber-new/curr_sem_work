package org.example.mebkuch.domain.service.reference_books;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.ProductSectionException;
import org.example.mebkuch.domain.models.product.ProductSectionModel;
import org.example.mebkuch.domain.repository.reference_books.IProductSectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductSectionService {

    private final IProductSectionRepository repository;


    public ProductSectionModel create(ProductSectionModel model) {

    if (repository.findByName(model.getName()).isPresent()){
        throw new ProductSectionException("Section with name already exists: " + model.getName());
    }

    return repository.save(model);
    }

    public ProductSectionModel getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductSectionException("Section not found with id: " + id));
    }

    public List<ProductSectionModel> getAll() {
        return repository.findAll();
    }


    public ProductSectionModel update(Long id, String newName) {
        return repository.updateNameById(id, newName)
                .orElseThrow(() -> new ProductSectionException("не существует такой секции по введенному id"));
    }


    public void delete(Long id) {
        boolean deleted = repository.deleteById(id);

        if (!deleted) {
            throw new ProductSectionException("Section not found with id: " + id);
        }
    }

}