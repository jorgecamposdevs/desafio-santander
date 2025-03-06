package com.inova.register.facades.impl;

import com.inova.register.dtos.requests.PatientsExamsRequestDTO;
import com.inova.register.facades.ExamsManagerFacade;
import com.inova.register.mappers.ExamsManagerMapper;
import com.inova.register.services.ExamsManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExamsManagerFacadeImpl implements ExamsManagerFacade {

    private final ExamsManagerService examsManagerService;

    private final ExamsManagerMapper examsManagerMapper;


    @Override
    public void registerPatientExam(PatientsExamsRequestDTO patientsExamsRequestDTO) {
        examsManagerService.registerPatientExam(examsManagerMapper
                .convertPatientsExamsRequestDTOToPatientExamEntity(patientsExamsRequestDTO));
    }

    @Override
    public void updatePatientExam(String id, PatientsExamsRequestDTO patientsExamsRequestDTO) {
        examsManagerService.updatePatientExam(id, examsManagerMapper.convertPatientsExamsRequestDTOToPatientExamEntity(patientsExamsRequestDTO));
    }
}
