package com.inova.register.controllers;

import com.inova.register.dtos.requests.AuthRequestDTO;
import com.inova.register.entities.UserEntity;
import com.inova.register.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(
            summary = "Registrar novo usuário",
            description = "Endpoint para cadastrar um novo usuário no sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuário cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida ou dados incorretos"),
            @ApiResponse(responseCode = "409", description = "Usuário já existente"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @PostMapping("/register")
    public ResponseEntity<UserEntity> register(@RequestBody AuthRequestDTO authRequestDTO) {
        return new ResponseEntity<>(authService.registerUser(authRequestDTO.getUserName(), authRequestDTO.getPassword()), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Login de usuário",
            description = "Autentica o usuário com e-mail e senha, retornando um token de acesso"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida"),
            @ApiResponse(responseCode = "401", description = "Credenciais inválidas"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody AuthRequestDTO authRequestDTO) {
        return new ResponseEntity<>(authService.login(authRequestDTO.getUserName(), authRequestDTO.getPassword()), HttpStatus.CREATED);
    }
}
