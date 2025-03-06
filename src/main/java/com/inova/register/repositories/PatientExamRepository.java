package com.inova.register.repositories;

import com.inova.register.entities.PatientExamEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientExamRepository extends MongoRepository<PatientExamEntity, String> {

    Page<PatientExamEntity> findAll(Pageable pageable);
}
