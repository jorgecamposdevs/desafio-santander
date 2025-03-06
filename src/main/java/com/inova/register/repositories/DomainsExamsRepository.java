package com.inova.register.repositories;

import com.inova.register.entities.DomainsExamsEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DomainsExamsRepository extends MongoRepository<DomainsExamsEntity, String> {

    @Query("{ 'name' : { $regex: ?0, $options: 'i' } }")
    List<DomainsExamsEntity> searchByName(String name);
}
