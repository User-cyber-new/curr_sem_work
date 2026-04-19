package org.example.mebkuch.domain.repository;

import org.example.mebkuch.domain.models.UserModel;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUserRepository {
    UserModel save(UserModel userModel);
    boolean isExistByUniqueFields(UserModel userModel);
    UserModel findUser(UserModel userModel);
}
