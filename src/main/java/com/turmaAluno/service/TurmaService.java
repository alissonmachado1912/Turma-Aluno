package com.turmaAluno.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turmaAluno.entities.Turma;
import com.turmaAluno.repository.TurmaRepository;

import java.util.List;

@Service
public class TurmaService {

	@Autowired
	private TurmaRepository repository;

	public List<Turma> listar() {
		return repository.findAll();
	}

	public Turma buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Turma salvar(Turma turma) {
		return repository.save(turma);
	}

	public Turma atualizar(Turma turma) {
		return repository.save(turma);
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}