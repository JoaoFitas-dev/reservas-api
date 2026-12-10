package com.joao.reservas_api.controller;


import com.joao.reservas_api.entity.Utilizador;
import com.joao.reservas_api.service.UtilizadorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/utilizadores")
public class UtilizadorController {

    private final UtilizadorService service;

    public UtilizadorController(UtilizadorService service){
        this.service=service;
    }

    @GetMapping("/{id}")
    public Utilizador obter(@PathVariable Long id){
        return service.obter(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Utilizador criar(@RequestBody Utilizador u) {
        return service.criar(u);
    }

    @PutMapping("/{id}")
    public Utilizador atualizar(@PathVariable Long id, @RequestBody Utilizador u){
        return service.atualizar(id, u);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id){
        service.apagar(id);
    }

    @GetMapping
    public List<Utilizador> listar(){
        return service.listar();
    }
}
