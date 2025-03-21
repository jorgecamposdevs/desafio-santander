package com.inova.register.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "exams")
public class PatientExamEntity {

    @Id
    private String id;

    private String patientId;
    private long accessNumber;
    private String name;
    private String dateBirth;
    private String genre;
    private String createdAt;
    private List<ExamsListEntity> exams;

    private String keySearch;
}
