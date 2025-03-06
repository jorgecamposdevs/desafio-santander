package com.inova.register.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientsExamsRequestDTO {

    private String name;
    private String dateBirth;
    private String genre;

    private List<ExamsListRequestDTO> exams;
}
