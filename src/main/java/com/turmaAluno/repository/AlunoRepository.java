package com.turmaAluno.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.turmaAluno.entities.Aluno;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    List<Aluno> findByCidade(String cidade);
}