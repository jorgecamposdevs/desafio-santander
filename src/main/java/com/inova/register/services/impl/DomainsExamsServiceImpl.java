package com.inova.register.services.impl;

import com.inova.register.entities.DomainsExamsEntity;
import com.inova.register.repositories.DomainsExamsRepository;
import com.inova.register.services.DomainsExamsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DomainsExamsServiceImpl implements DomainsExamsService {


    private final DomainsExamsRepository domainsExamsRepository;

    @Override
    public void create(DomainsExamsEntity domainsExamsEntity) {
        domainsExamsRepository.save(domainsExamsEntity);
    }

    @Override
    public List<DomainsExamsEntity> findAll() {
        return domainsExamsRepository.findAll();
    }

    @Override
    public DomainsExamsEntity update(String id, DomainsExamsEntity domainsExamsEntity) {
        domainsExamsEntity.setId(id);
        return domainsExamsRepository.save(domainsExamsEntity);
    }

    @Override
    public List<DomainsExamsEntity> searchByName(String name) {
        return domainsExamsRepository.searchByName(name);
    }

    @Override
    public Optional<DomainsExamsEntity> searchByValue(String value) {
        value = formatValue(value);
        return domainsExamsRepository.searchByValue(value);
    }

    private String formatValue(String value) {
        if (value == null) return null;
        if (value.matches("^\\d$")) {
            return "0" + value;
        }
        return value;
    }
}
