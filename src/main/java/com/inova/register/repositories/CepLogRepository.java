package com.inova.register.repositories;

import com.inova.register.entities.CepLogEntities;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CepLogRepository extends MongoRepository<CepLogEntities, String> {
}
