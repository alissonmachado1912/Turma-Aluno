package com.turmaAluno.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.turmaAluno.entities.Turma;
import com.turmaAluno.service.TurmaService;

import java.util.List;

@RestController
@RequestMapping("/turmas")
@CrossOrigin("*")
public class TurmaController {

    @Autowired
    private TurmaService service;

    @GetMapping
    public List<Turma> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Turma buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Turma salvar(@RequestBody Turma turma) {
        return service.salvar(turma);
    }

    @PutMapping
    public Turma atualizar(@RequestBody Turma turma) {
        return service.atualizar(turma);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}