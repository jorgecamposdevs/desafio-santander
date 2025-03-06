package com.inova.register.controllers;

import com.inova.register.dtos.requests.AuthRequestDTO;
import com.inova.register.entities.UserEntity;
import com.inova.register.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserEntity> register(@RequestBody AuthRequestDTO authRequestDTO) {
        return new ResponseEntity<>(authService.registerUser(authRequestDTO.getUserName(), authRequestDTO.getPassword()), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody AuthRequestDTO authRequestDTO) {
        return new ResponseEntity<>(authService.login(authRequestDTO.getUserName(), authRequestDTO.getPassword()), HttpStatus.CREATED);
    }
}
