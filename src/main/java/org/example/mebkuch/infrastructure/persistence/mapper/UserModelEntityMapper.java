package org.example.mebkuch.infrastructure.persistence.mapper;

import org.example.mebkuch.domain.models.UserModel;
import org.example.mebkuch.infrastructure.persistence.entities.UserEntity;

public class UserModelEntityMapper {
    public static UserEntity toEntity(UserModel userModel){
        return UserEntity.builder()
                .name(userModel.getName())
                .surname(userModel.getSurname())
                .mail(userModel.getMail())
                .telephoneNumber(userModel.getTelephoneNumber())
                .password(userModel.getPassword())
                .build();
    }

    public static UserModel toModel(UserEntity userEntity){
        return UserModel.builder()
                .name(userEntity.getName())
                .surname(userEntity.getSurname())
                .mail(userEntity.getMail())
                .telephoneNumber(userEntity.getTelephoneNumber())
                .userRole(userEntity.getUserRole())
                .userStatus(userEntity.getUserStatus())
                .build();
    }
}
