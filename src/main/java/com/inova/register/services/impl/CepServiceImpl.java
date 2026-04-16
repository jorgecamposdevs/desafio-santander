package com.inova.register.services.impl;

import com.inova.register.dtos.responses.CepResponseDTO;
import com.inova.register.entities.CepLogEntities;
import com.inova.register.repositories.CepLogRepository;
import com.inova.register.services.CepService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class CepServiceImpl implements CepService {

    private final CepLogRepository cepLogRepository;


    @Override
    public CepResponseDTO getCep(String cep) {

        long init = System.nanoTime();

        try {
            CepResponseDTO response = WebClient.builder()
                    .baseUrl("https://viacep.com.br/ws")
                    .build()
                    .get()
                    .uri("/{cep}/json", cep)
                    .retrieve()
                    .bodyToMono(CepResponseDTO.class)
                    .block();

            if (response == null || response.getCep() == null) {
                log.error("CEP não encontrado: {}", cep);
                throw new RuntimeException("CEP não encontrado");
            }

            saveLogServiceCep(cep, "SUCCESS", "Consulta realizada com sucesso", init);

            return response;

        } catch (Exception exception) {
            saveLogServiceCep(cep, "ERROR", exception.getMessage(), init);
            log.error("Erro ao consultar CEP {}: {}", cep, exception.getMessage());

            throw exception;
        }

    }

    private void saveLogServiceCep(String cep, String status, String mensagem, long inicio) {

        long tempo = System.currentTimeMillis() - inicio;

        CepLogEntities log = CepLogEntities.builder()
                .cep(cep)
                .status(status)
                .mensagem(mensagem)
                .dataHora(LocalDateTime.now())
                .tempoMs(tempo)
                .build();

        cepLogRepository.save(log);
    }
}