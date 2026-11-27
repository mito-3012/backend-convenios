
package com.example.convenios.controller;

import com.example.convenios.entity.Convenio;
import com.example.convenios.service.ConvenioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/convenios")
public class ConvenioController {

    private final ConvenioService service;

    public ConvenioController(ConvenioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Convenio> obtenerConvenios() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Convenio obtenerConvenio(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}
