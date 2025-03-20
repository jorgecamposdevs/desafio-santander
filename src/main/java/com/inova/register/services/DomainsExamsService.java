package com.inova.register.services;

import com.inova.register.entities.DomainsExamsEntity;

import java.util.List;
import java.util.Optional;

public interface DomainsExamsService {

    void create(DomainsExamsEntity domainsExamsEntity);

    List<DomainsExamsEntity> findAll();

    DomainsExamsEntity update(String id, DomainsExamsEntity domainsExamsEntity);

    List<DomainsExamsEntity> searchByName(String name);

    Optional<DomainsExamsEntity> searchByValue(String value);
}
