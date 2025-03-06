package com.inova.register.services.impl;

import com.inova.register.entities.DomainsGenresEntity;
import com.inova.register.repositories.DomainsGenresRepository;
import com.inova.register.services.DomainsGenresService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DomainsGenresServiceImpl implements DomainsGenresService {

    private final DomainsGenresRepository domainsGenresRepository;

    @Override
    public DomainsGenresEntity create(DomainsGenresEntity domainsGenresEntity) {
        return domainsGenresRepository.save(domainsGenresEntity);
    }

    @Override
    public List<DomainsGenresEntity> getAll() {
        return domainsGenresRepository.findAll();
    }
}
