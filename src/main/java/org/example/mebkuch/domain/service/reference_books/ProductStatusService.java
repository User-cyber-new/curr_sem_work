package org.example.mebkuch.domain.service.reference_books;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.ProductStatusException;
import org.example.mebkuch.domain.models.reference_book.ProductStatusModel;
import org.example.mebkuch.domain.repository.reference_books.IProductStatusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductStatusService {

    private final IProductStatusRepository repository;

    public ProductStatusModel create(ProductStatusModel model) {

        if (repository.findByName(model.getName()).isPresent()) {
            throw new ProductStatusException(
                    "Status with name already exists: " + model.getName()
            );
        }

        return repository.save(model);
    }

    public ProductStatusModel getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ProductStatusException("Status not found with id: " + id)
                );
    }

    public List<ProductStatusModel> getAll() {
        return repository.findAll();
    }

    public ProductStatusModel update(Long id, String newName) {
        return repository.updateNameById(id, newName)
                .orElseThrow(() ->
                        new ProductStatusException("Status not found with id: " + id)
                );
    }

    public void delete(Long id) {
        boolean deleted = repository.deleteById(id);

        if (!deleted) {
            throw new ProductStatusException("Status not found with id: " + id);
        }
    }
}