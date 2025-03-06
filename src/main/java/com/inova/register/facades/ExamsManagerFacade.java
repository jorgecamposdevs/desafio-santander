package com.inova.register.facades;

import com.inova.register.dtos.requests.PatientsExamsRequestDTO;

public interface ExamsManagerFacade {

    void registerPatientExam(PatientsExamsRequestDTO patientsExamsRequestDTO);

    void updatePatientExam(String id, PatientsExamsRequestDTO patientsExamsRequestDTO);
}
