package org.example.mebkuch.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.UserModel;
import org.example.mebkuch.domain.repository.IUserRepository;
import org.example.mebkuch.infrastructure.persistence.entities.UserEntity;
import org.example.mebkuch.infrastructure.persistence.mapper.UserModelEntityMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Primary
public class UserRepositoryImpl implements IUserRepository {

    private final UserRepositoryJpa userRepositoryJpa;

    @Override
    public UserModel save(UserModel userModel) {
        userRepositoryJpa.save(UserModelEntityMapper.toEntity(userModel));
        return userModel;
    }

    @Override
    public boolean isExistByUniqueFields(UserModel userModel) {
        UserEntity userEntity = UserModelEntityMapper.toEntity(userModel);
        return userRepositoryJpa.existsByMailOrTelephoneNumber(userEntity.getMail(), userEntity.getTelephoneNumber());
    }
}
