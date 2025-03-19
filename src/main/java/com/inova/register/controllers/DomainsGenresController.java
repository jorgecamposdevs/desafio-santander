package com.inova.register.controllers;

import com.inova.register.entities.DomainsGenresEntity;
import com.inova.register.services.DomainsGenresService;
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
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RestController
@RequestMapping("v1/genres")
@RequiredArgsConstructor
public class DomainsGenresController {

    private final DomainsGenresService domainsGenresService;

    @Operation(
            summary = "Criar um novo gênero",
            description = "Endpoint para cadastrar um novo domínio de genêro"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Gênero cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida ou dados incorretos"),
            @ApiResponse(responseCode = "409", description = "Gênero já existente"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping
    public ResponseEntity<DomainsGenresEntity> create(@RequestBody DomainsGenresEntity domainsGenresEntity) {
        return new ResponseEntity<>(domainsGenresService.create(domainsGenresEntity), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Listar gêneros",
            description = "Retorna todos os gêneros disponíveis para cadastro de usuários ou pacientes"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de gêneros retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<DomainsGenresEntity>> getAll() {
        return new ResponseEntity<>(domainsGenresService.getAll(), HttpStatus.OK);
    }
}
