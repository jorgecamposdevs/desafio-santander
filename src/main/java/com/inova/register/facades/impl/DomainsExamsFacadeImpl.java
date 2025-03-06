package com.inova.register.facades.impl;

import com.inova.register.dtos.requests.DomainsExamsRequestDTO;
import com.inova.register.facades.DomainsExamsFacade;
import com.inova.register.mappers.DomainsExamsMapper;
import com.inova.register.services.DomainsExamsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DomainsExamsFacadeImpl implements DomainsExamsFacade {

    private final DomainsExamsService domainsExamsService;

    private final DomainsExamsMapper domainsExamsMapper;

    @Override
    public void create(DomainsExamsRequestDTO domainsExamsRequestDTO) {
        domainsExamsService.create(domainsExamsMapper.convertDomainsExamsRequestDTOToDomainsExamsEntity(domainsExamsRequestDTO));
    }
}
