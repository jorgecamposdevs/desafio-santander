package com.inova.register.services;

import com.inova.register.entities.DomainsGenresEntity;

import java.util.List;

public interface DomainsGenresService {

    DomainsGenresEntity create(DomainsGenresEntity domainsGenresEntity);
    List<DomainsGenresEntity> getAll();
}
