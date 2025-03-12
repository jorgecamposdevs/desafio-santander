package com.inova.register.controllers;

import com.inova.register.dtos.requests.PatientsExamsRequestDTO;
import com.inova.register.entities.PatientExamEntity;
import com.inova.register.facades.ExamsManagerFacade;
import com.inova.register.services.ExamsManagerService;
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

    @PostMapping
    public ResponseEntity<Void> registerPatientExam(@RequestBody PatientsExamsRequestDTO patientsExamsRequestDTO) {
        examsManagerFacade.registerPatientExam(patientsExamsRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<PatientExamEntity>> getAllWithPagination(@RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size,
                                                                        @RequestParam(required = false, value = "sortFields") List<String> sortFields,
                                                                        @RequestParam List<String> sortDirections) {
        return new ResponseEntity<>(examsManagerService.getAllWithPagination(page, size, sortFields, sortDirections), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updatePatientExam(@PathVariable String id,
                                                  @RequestBody PatientsExamsRequestDTO patientsExamsRequestDTO) {
        examsManagerFacade.updatePatientExam(id, patientsExamsRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<PatientExamEntity>> findById(@PathVariable String id) {
        return new ResponseEntity<>(examsManagerService.findById(id), HttpStatus.OK);
    }
}
