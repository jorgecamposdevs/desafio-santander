package com.inova.register.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "exams")
public class PatientExamEntity {

    @Id
    private String id;

    private String patientId;
    private String accessNumber;
    private String name;
    private String dateBirth;
    private String genre;
    private String createdAt;
    private List<ExamsListEntity> exams;


    public void prePersist() {
        if (this.patientId == null || this.patientId.isEmpty()) {
            this.patientId = UUID.randomUUID().toString();
        }
        if (this.accessNumber == null || this.accessNumber.isEmpty()) {
            this.accessNumber = UUID.randomUUID().toString();
        }
    }
}
