package com.inova.register.services;

import com.inova.register.entities.PatientExamEntity;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface ExamsManagerService {

    void registerPatientExam(PatientExamEntity patientExamEntity);

    Page<PatientExamEntity> getAllWithPagination(int page, int size);

    void updatePatientExam(String id, PatientExamEntity patientExamEntity);

    Optional<PatientExamEntity> findById(String id);
}
