package com.turmaAluno.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.turmaAluno.entities.Aluno;
import com.turmaAluno.service.AlunoService;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@CrossOrigin("*")
public class AlunoController {

    @Autowired
    private AlunoService service;

    @GetMapping
    public List<Aluno> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Aluno salvar(@RequestBody Aluno aluno) {
        return service.salvar(aluno);
    }

    @PutMapping
    public Aluno atualizar(@RequestBody Aluno aluno) {
        return service.atualizar(aluno);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @GetMapping("/cidade/{cidade}")
    public List<Aluno> buscarPorCidade(@PathVariable String cidade) {
        return service.buscarPorCidade(cidade);
    }
}