package com.inova.register.services.impl;

import com.inova.register.entities.PatientExamEntity;
import com.inova.register.repositories.PatientExamRepository;
import com.inova.register.services.ExamsManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class ExamsManagerServiceImpl implements ExamsManagerService {

    private final PatientExamRepository patientExamRepository;


    @Override
    public void registerPatientExam(PatientExamEntity patientExamEntity) {
        patientExamRepository.save(patientExamEntity);
    }

    @Override
    public Page<PatientExamEntity> getAllWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return patientExamRepository.findAll(pageable);
    }

    @Override
    public void updatePatientExam(String id, PatientExamEntity patientExamEntity) {
        patientExamEntity.setId(id);
        patientExamRepository.save(patientExamEntity);
    }

    @Override
    public Optional<PatientExamEntity> findById(String id) {
        return patientExamRepository.findById(id);
    }
}
