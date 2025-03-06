package com.inova.register.services;

import com.inova.register.entities.UserEntity;

public interface AuthService {

    UserEntity registerUser(String userName, String password);
    boolean login(String userName, String password);
}
