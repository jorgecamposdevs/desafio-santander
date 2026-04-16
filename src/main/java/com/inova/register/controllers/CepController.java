package com.inova.register.controllers;

import com.inova.register.dtos.responses.CepResponseDTO;
import com.inova.register.services.CepService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep")
@RequiredArgsConstructor
public class CepController {

    private final CepService cepService;

    @Operation(
            summary = "Consultar endereço por CEP",
            description = "Realiza a consulta de um endereço a partir do CEP informado, utilizando integração com serviço externo"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "CEP inválido ou mal formatado"),
            @ApiResponse(responseCode = "404", description = "CEP não encontrado"),
            @ApiResponse(responseCode = "502", description = "Erro ao consumir serviço externo de CEP"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @GetMapping("/{cep}")
    public CepResponseDTO getCep(@PathVariable String cep) {
        return cepService.getCep(cep);
    }
}