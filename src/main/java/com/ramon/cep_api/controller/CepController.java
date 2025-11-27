package com.ramon.cep_api.controller;

import com.ramon.cep_api.client.EnderecoResponse;
import com.ramon.cep_api.service.CepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/consultas")
public class CepController {

    @Autowired
    private CepService service;

    @GetMapping("/{cep}")
    public ResponseEntity<EnderecoResponse> consultarCep(@PathVariable String cep){
        EnderecoResponse response = service.consultarEGuardar(cep);
        return ResponseEntity.ok(response);
    }
}
