package com.inova.register.mappers;

import com.inova.register.dtos.requests.ExamsListRequestDTO;
import com.inova.register.dtos.requests.PatientsExamsRequestDTO;
import com.inova.register.entities.ExamsListEntity;
import com.inova.register.entities.PatientExamEntity;
import com.inova.register.enums.TimeZoneEnum;
import com.inova.register.utils.IdGeneratorUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ExamsManagerMapper {

    private final IdGeneratorUtils  idGeneratorUtils;


    public PatientExamEntity convertPatientsExamsRequestDTOToPatientExamEntity(PatientsExamsRequestDTO patientsExamsRequestDTO) {
        List<ExamsListEntity> list = new ArrayList<>();
        PatientExamEntity patientExamEntity = new PatientExamEntity();
        patientExamEntity.setName(patientsExamsRequestDTO.getName());
        patientExamEntity.setDateBirth(patientsExamsRequestDTO.getDateBirth());
        patientExamEntity.setGenre(patientsExamsRequestDTO.getGenre());
        patientExamEntity.setCreatedAt(convertUTCBrazilianFormat(String.valueOf(Instant.now())));
        patientExamEntity.setPatientId(IdGeneratorUtils.generateNumericId(8));
        patientExamEntity.setAccessNumber(idGeneratorUtils.getNextSequence());

        String result = remove(patientsExamsRequestDTO.getName() +
                patientsExamsRequestDTO.getDateBirth()).replaceAll("\\s+", "").toLowerCase();

        patientExamEntity.setKeySearch(result);

        for (ExamsListRequestDTO examsListRequestDTO : patientsExamsRequestDTO.getExams()) {
            ExamsListEntity examsListEntity = new ExamsListEntity();
            examsListEntity.setName(examsListRequestDTO.getName());
            list.add(examsListEntity);
        }

        patientExamEntity.setExams(list);

        return patientExamEntity;
    }

    private static String convertUTCBrazilianFormat(String date) {
        Instant instant = Instant.parse(date);
        ZonedDateTime zonedDateTime = instant.atZone(ZoneId.of(TimeZoneEnum.AMERICA_SAO_PAULO.getZoneId()));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeZoneEnum.AMERICA_SAO_PAULO.getPatterns());
        return zonedDateTime.format(formatter);
    }


    public static String remove(String input) {
        if (input == null) return null;
        return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}", "");
    }

}
