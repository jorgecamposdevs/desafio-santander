package com.inova.register.services.impl;

import com.inova.register.dtos.responses.ResumesExamsResponseDTO;
import com.inova.register.entities.PatientExamEntity;
import com.inova.register.repositories.PatientExamRepository;
import com.inova.register.services.ExamsManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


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

    @Override
    public Map<LocalDate, Long> getExamsByDay(YearMonth month) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");

        return patientExamRepository.findAll().stream()
                .map(r -> Map.entry(
                        LocalDateTime.parse(r.getCreatedAt(), formatter).toLocalDate(),
                        r.getExams().size()
                ))
                .filter(entry -> YearMonth.from(entry.getKey()).equals(month))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.summingLong(Map.Entry::getValue)
                ));
    }

    @Override
    public ResumesExamsResponseDTO getResumesExams(YearMonth month) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");

        Map<LocalDate, Long> examsDay = patientExamRepository.findAll().stream()
                .map(r -> Map.entry(
                        LocalDateTime.parse(r.getCreatedAt(), formatter).toLocalDate(),
                        r.getExams().size()
                ))
                .filter(entry -> YearMonth.from(entry.getKey()).equals(month))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.summingLong(Map.Entry::getValue)
                ));

        long totalExams = examsDay.values().stream().mapToLong(Long::longValue).sum();
        int totalDaysWithExams = examsDay.size();
        double media = totalDaysWithExams == 0 ? 0.0 : (double) totalExams / totalDaysWithExams;

        return new ResumesExamsResponseDTO(totalDaysWithExams, totalExams, media, examsDay);
    }
}
