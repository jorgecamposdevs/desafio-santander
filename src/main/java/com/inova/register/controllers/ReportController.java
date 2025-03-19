package com.inova.register.controllers;

import com.inova.register.dtos.responses.ResumesExamsResponseDTO;
import com.inova.register.services.ExamsManagerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;

@RestController
@RequestMapping("/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ExamsManagerService examsManagerService;

    @Operation(
            summary = "Relatório de exames por dia",
            description = "Retorna um relatório com a quantidade de exames realizados por dia em um mês específico"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetro de mês inválido"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/exams-days")
    public ResponseEntity<Map<LocalDate, Long>> getReports(@RequestParam (required = true, value = "month") @DateTimeFormat(pattern = "MM-yyyy") YearMonth month) {
        return new ResponseEntity<>(examsManagerService.getExamsByDay(month), HttpStatus.OK);

    }

    @Operation(
            summary = "Obter resumo geral de exames",
            description = "Retorna um resumo com total de exames, média diária e dias com exames no mês informado"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Resumo retornado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetro de mês inválido"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/resumes-exams")
    public ResponseEntity<ResumesExamsResponseDTO> getResumes(@RequestParam(name = "month") @DateTimeFormat(pattern = "MM-yyyy") YearMonth month) {
        return new ResponseEntity<>(examsManagerService.getResumesExams(month), HttpStatus.OK);
    }
}
