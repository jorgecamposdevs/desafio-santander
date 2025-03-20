package com.inova.register.controllers;

import com.inova.register.dtos.requests.DomainsExamsRequestDTO;
import com.inova.register.entities.DomainsExamsEntity;
import com.inova.register.facades.DomainsExamsFacade;
import com.inova.register.services.DomainsExamsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@RestController
@RequestMapping("v1/domains")
@RequiredArgsConstructor
@Slf4j
public class DomainsExamsController {

    private final DomainsExamsFacade domainsExamsFacade;

    private final DomainsExamsService domainsExamsService;

    @Operation(
            summary = "Cadastrar novo domínio de exame",
            description = "Cria um novo domínio de exame no sistema com nome e código"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Domínio de exame criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida ou campos obrigatórios ausentes"),
            @ApiResponse(responseCode = "409", description = "Domínio de exame já existente"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody DomainsExamsRequestDTO domainsExamsRequestDTO) {
        domainsExamsFacade.create(domainsExamsRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(
            summary = "Listar domínios de exames",
            description = "Retorna todos os domínios de exames disponíveis no sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @GetMapping
    public ResponseEntity<List<DomainsExamsEntity>> findAll() {
        return new ResponseEntity<>(domainsExamsService.findAll(), HttpStatus.OK);
    }

    @Operation(
            summary = "Atualizar domínio de exame",
            description = "Atualiza os dados de um domínio de exame existente, como código e descrição"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Domínio de exame atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida ou campos incorretos"),
            @ApiResponse(responseCode = "404", description = "Domínio de exame não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @PutMapping("/{id}")
    public ResponseEntity<DomainsExamsEntity> update(@PathVariable String id,
                                                     @RequestBody DomainsExamsEntity domainsExamsEntity) {
        return new ResponseEntity<>(domainsExamsService.update(id, domainsExamsEntity), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Buscar domínios de exames por nome",
            description = "Retorna a lista de domínios de exames que contenham o nome informado (busca parcial e case-insensitive)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Domínios encontrados com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetro de busca inválido"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @GetMapping("/search")
    public ResponseEntity<List<DomainsExamsEntity>> searchByName(@RequestParam(required = true, value = "name") String name) {
        List<DomainsExamsEntity> list = domainsExamsService.searchByName(name);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @Operation(
            summary = "Buscar domínios de exames pelo código do exame",
            description = "Retorna a lista de domínios de exames que contenham o nome informado (busca parcial e case-insensitive)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Domínios encontrados com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetro de busca inválido"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @GetMapping("/search-by-value")
    public ResponseEntity<DomainsExamsEntity> searchByValue(@RequestParam(required = true, value = "value") String value) {
        return domainsExamsService.searchByValue(value)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity
                        .noContent()
                        .build());
    }
}
