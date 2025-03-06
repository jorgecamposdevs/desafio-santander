package com.inova.register.repositories;

import com.inova.register.entities.DomainsGenresEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DomainsGenresRepository extends MongoRepository<DomainsGenresEntity, String> {

}
