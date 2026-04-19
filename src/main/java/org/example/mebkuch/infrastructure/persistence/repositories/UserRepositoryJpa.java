package org.example.mebkuch.infrastructure.persistence.repositories;

import org.example.mebkuch.infrastructure.persistence.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepositoryJpa extends JpaRepository<UserEntity, Long> {
    boolean existsByMailOrTelephoneNumber(String mail, String telephoneNumber);

    @Query("SELECT u FROM UserEntity u WHERE (u.mail=:contact or u.telephoneNumber=:contact)")
    Optional<UserEntity> findUserEntity(String contact);
}
