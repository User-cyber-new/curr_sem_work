package org.example.mebkuch.domain.service;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.models.UserModel;
import org.example.mebkuch.domain.repository.IUserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private IUserRepository IUserRepository;

    public void register(UserModel userModel){
        IUserRepository.save(userModel);
    }
}
