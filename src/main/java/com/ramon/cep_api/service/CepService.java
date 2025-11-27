package com.ramon.cep_api.service;

import com.ramon.cep_api.client.EnderecoResponse;
import com.ramon.cep_api.client.ViaCepClient;
import com.ramon.cep_api.entity.ConsultaLog;
import com.ramon.cep_api.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CepService {

    @Autowired
    private ViaCepClient viaCepClient;

    @Autowired
    private ConsultaRepository repository;

    public EnderecoResponse consultarEGuardar(String cep){
        EnderecoResponse endereco = viaCepClient.buscarEndereco(cep);
        ConsultaLog log = new ConsultaLog();
        log.setCep(endereco.cep());
        log.setCidade(endereco.localidade());
        log.setEstado(endereco.uf());
        log.setDateConsulta(LocalDateTime.now());

        repository.save(log);

        return endereco;
    }
}
