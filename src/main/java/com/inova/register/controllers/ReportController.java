package com.inova.register.controllers;

import com.inova.register.dtos.responses.ResumesExamsResponseDTO;
import com.inova.register.services.ExamsManagerService;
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

    @GetMapping("/exams-days")
    public ResponseEntity<Map<LocalDate, Long>> getReports(@RequestParam (required = true, value = "month") @DateTimeFormat(pattern = "MM-yyyy") YearMonth month) {
        return new ResponseEntity<>(examsManagerService.getExamsByDay(month), HttpStatus.OK);

    }

    @GetMapping("/resumes-exams")
    public ResponseEntity<ResumesExamsResponseDTO> getResumes(@RequestParam(name = "month") @DateTimeFormat(pattern = "MM-yyyy") YearMonth month) {
        return new ResponseEntity<>(examsManagerService.getResumesExams(month), HttpStatus.OK);
    }
}
