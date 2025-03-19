package com.inova.register.controllers;

import com.inova.register.dtos.requests.PatientsExamsRequestDTO;
import com.inova.register.entities.PatientExamEntity;
import com.inova.register.facades.ExamsManagerFacade;
import com.inova.register.services.ExamsManagerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("v1/exams")
@RequiredArgsConstructor
public class ExamsManagerController {

    private final ExamsManagerFacade examsManagerFacade;

    private final ExamsManagerService examsManagerService;

    @Operation(
            summary = "Registrar exame de paciente",
            description = "Registra um novo exame para um paciente existente no sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Exame registrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Paciente não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping
    public ResponseEntity<Void> registerPatientExam(@RequestBody PatientsExamsRequestDTO patientsExamsRequestDTO) {
        examsManagerFacade.registerPatientExam(patientsExamsRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(
            summary = "Listar usuários com paginação",
            description = "Retorna uma lista paginada de usuários, com suporte a ordenação e número de página"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros de paginação inválidos"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @GetMapping
    public ResponseEntity<Page<PatientExamEntity>> getAllWithPagination(@RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size,
                                                                        @RequestParam(required = false, value = "sortFields") List<String> sortFields,
                                                                        @RequestParam List<String> sortDirections) {
        return new ResponseEntity<>(examsManagerService.getAllWithPagination(page, size, sortFields, sortDirections), HttpStatus.OK);
    }

    @Operation(
            summary = "Atualizar exame de paciente",
            description = "Atualiza os dados de um exame já registrado para um paciente específico"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Exame atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida ou dados incorretos"),
            @ApiResponse(responseCode = "404", description = "Exame ou paciente não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> updatePatientExam(@PathVariable String id,
                                                  @RequestBody PatientsExamsRequestDTO patientsExamsRequestDTO) {
        examsManagerFacade.updatePatientExam(id, patientsExamsRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(
            summary = "Buscar exame de paciente por ID",
            description = "Retorna os dados de um exame de paciente a partir do ID informado"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Exame encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Exame não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Optional<PatientExamEntity>> findById(@PathVariable String id) {
        return new ResponseEntity<>(examsManagerService.findById(id), HttpStatus.OK);
    }
}
