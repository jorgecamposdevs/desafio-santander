package com.inova.register.services;

import com.inova.register.dtos.responses.CepResponseDTO;

public interface CepService {

    CepResponseDTO getCep(String cep);
}