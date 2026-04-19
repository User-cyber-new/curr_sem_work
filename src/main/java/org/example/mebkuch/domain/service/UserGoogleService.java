package org.example.mebkuch.domain.service;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.UserException;
import org.example.mebkuch.domain.models.UserModel;
import org.example.mebkuch.domain.repository.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserGoogleService {

    private final IUserRepository userRepository;

    public void register(UserModel userModel){
        if (!userRepository.isExistByUniqueFields(userModel)){
            userRepository.save(userModel);
        }
    }
}
