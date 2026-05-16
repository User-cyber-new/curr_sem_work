package org.example.mebkuch.domain.service.reference_books;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.ProductTypeException;
import org.example.mebkuch.domain.models.reference_book.ProductTypeModel;
import org.example.mebkuch.domain.repository.reference_books.IProductTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductTypeService {

    private final IProductTypeRepository iProductTypeRepository;

    public ProductTypeModel create(ProductTypeModel model) {

        if (iProductTypeRepository.findByName(model.getName()).isPresent()) {
            throw new ProductTypeException(
                    "Type with name already exists: " + model.getName()
            );
        }

        return iProductTypeRepository.save(model);
    }


    public ProductTypeModel getById(Long id) {
        return iProductTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ProductTypeException("Type not found with id: " + id)
                );
    }


    public List<ProductTypeModel> getAll() {
        return iProductTypeRepository.findAll();
    }


    public ProductTypeModel update(Long id, String newName) {
        return iProductTypeRepository.updateNameById(newName, id)
                .orElseThrow(() ->
                        new ProductTypeException("Error updating type with id: " + id)
                );
    }

    public ProductTypeModel getByName(String name){
        Optional<ProductTypeModel> productTypeModellOptional = iProductTypeRepository.findByName(name);

        if (productTypeModellOptional.isEmpty()){
            throw new ProductTypeException("данный товар не найден по имени");
        }

        return productTypeModellOptional.get();

    }


    public void delete(Long id) {

        boolean deleted = iProductTypeRepository.deleteById(id);

        if (!deleted) {
            throw new ProductTypeException("Type not found with id: " + id);
        }
    }



}