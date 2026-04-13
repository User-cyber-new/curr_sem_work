package org.example.mebkuch.infrastructure.persistence.repositories;

import org.example.mebkuch.infrastructure.persistence.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositoryJpa extends JpaRepository<UserEntity, Long> {
    boolean existsByMailOrTelephoneNumber(String mail, String telephoneNumber);
}
