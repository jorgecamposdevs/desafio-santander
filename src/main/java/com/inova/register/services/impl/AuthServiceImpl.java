package com.inova.register.services.impl;

import com.inova.register.entities.UserEntity;
import com.inova.register.repositories.UserRepository;
import com.inova.register.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public UserEntity registerUser(String userName, String password) {

        if (userRepository.findByUserName(userName).isPresent()) {
            throw new RuntimeException("user already exists");
        }

        String hashedPassword = passwordEncoder.encode(password);
        UserEntity user = new UserEntity(null, userName, hashedPassword);

        return userRepository.save(user);
    }

    @Override
    public boolean login(String userName, String password) {
        Optional<UserEntity> user = userRepository.findByUserName(userName);

        if (user.isEmpty()) {
            return false;
        }

        UserEntity userEntity = user.get();

        return passwordEncoder.matches(password, userEntity.getPassword());
    }
}
