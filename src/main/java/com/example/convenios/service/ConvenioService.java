
package com.example.convenios.service;

import com.example.convenios.entity.Convenio;
import com.example.convenios.repository.ConvenioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ConvenioService {

    private final ConvenioRepository repository;

    public ConvenioService(ConvenioRepository repository) {
        this.repository = repository;
    }

    public List<Convenio> listar() {
        return repository.findAll();
    }

    public Convenio buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "No se encontró el convenio con ID: " + id
                        )
                );
    }
}
