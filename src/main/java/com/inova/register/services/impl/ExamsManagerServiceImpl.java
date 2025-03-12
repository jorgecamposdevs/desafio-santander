package com.inova.register.services.impl;

import com.inova.register.entities.PatientExamEntity;
import com.inova.register.repositories.PatientExamRepository;
import com.inova.register.services.ExamsManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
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
    public Page<PatientExamEntity> getAllWithPagination(int page, int size, List<String> sortFields, List<String> sortDirections) {
        Sort sort = Sort.unsorted();

        for(int i = 0; i < sortFields.size(); i++) {
            String field = sortFields.get(i);
            String direction = sortDirections.size() > i ? sortDirections.get(i) : "asc";

            Sort newSort = direction.equalsIgnoreCase("desc") ? Sort.by(field).descending() : Sort.by(field).ascending();
            sort = sort.and(newSort);
        }

        Pageable pageable = PageRequest.of(page, size, sort);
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
