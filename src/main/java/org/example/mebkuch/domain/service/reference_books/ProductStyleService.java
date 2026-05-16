package org.example.mebkuch.domain.service.reference_books;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.ProductStyleException;
import org.example.mebkuch.domain.models.reference_book.ProductStyleModel;
import org.example.mebkuch.domain.repository.reference_books.IProductStyleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductStyleService {

    private final IProductStyleRepository repository;

    public ProductStyleModel create(ProductStyleModel model) {

        if (repository.findByName(model.getName()).isPresent()) {
            throw new ProductStyleException(
                    "Style with name already exists: " + model.getName()
            );
        }

        return repository.save(model);
    }

    public ProductStyleModel getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ProductStyleException("Style not found with id: " + id)
                );
    }

    public List<ProductStyleModel> getAll() {
        return repository.findAll();
    }

    public ProductStyleModel update(Long id, String newName) {
        return repository.updateNameById(newName, id).orElseThrow(() -> new ProductStyleException("ошибка при обновлении"));
    }


    public void delete(Long id) {

        boolean deleted = repository.deleteById(id);

        if (!deleted) {
            throw new ProductStyleException("Style not found with id: " + id);
        }
    }
}