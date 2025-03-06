package com.inova.register.mappers;

import com.inova.register.dtos.requests.DomainsExamsRequestDTO;
import com.inova.register.entities.DomainsExamsEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DomainsExamsMapper {

    public DomainsExamsEntity convertDomainsExamsRequestDTOToDomainsExamsEntity(DomainsExamsRequestDTO domainsExamsRequestDTO) {
        DomainsExamsEntity domainsExamsEntity = new DomainsExamsEntity();
        domainsExamsEntity.setName(domainsExamsRequestDTO.getName());
        domainsExamsEntity.setValue(domainsExamsRequestDTO.getValue());

        return domainsExamsEntity;
    }
}
