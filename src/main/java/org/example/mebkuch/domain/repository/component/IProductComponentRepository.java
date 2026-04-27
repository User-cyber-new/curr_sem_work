package org.example.mebkuch.domain.repository.component;

import org.example.mebkuch.domain.models.component.ProductComponentModel;
import org.example.mebkuch.infrastructure.persistence.entities.component.ProductComponentEntity;

import java.util.Optional;

public interface IProductComponentRepository {
     Optional<ProductComponentModel> save(ProductComponentModel productComponentModel);
}
