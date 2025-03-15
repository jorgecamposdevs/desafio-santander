package com.inova.register.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResumesExamsResponseDTO {

    private int totalDaysWithExams;
    private long totalExams;
    private double mediaExamsPerDay;
    private Map<LocalDate, Long> examsPerDay;
}
