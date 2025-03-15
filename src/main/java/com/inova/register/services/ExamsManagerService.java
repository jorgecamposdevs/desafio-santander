package com.inova.register.services;

import com.inova.register.dtos.responses.ResumesExamsResponseDTO;
import com.inova.register.entities.PatientExamEntity;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ExamsManagerService {

    void registerPatientExam(PatientExamEntity patientExamEntity);

    Page<PatientExamEntity> getAllWithPagination(int page, int size, List<String> sortFields, List<String> sortDirections);

    void updatePatientExam(String id, PatientExamEntity patientExamEntity);

    Optional<PatientExamEntity> findById(String id);

    Map<LocalDate, Long> getExamsByDay(YearMonth month);

    ResumesExamsResponseDTO getResumesExams(YearMonth month);
}
