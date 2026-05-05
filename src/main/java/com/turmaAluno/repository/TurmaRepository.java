package com.turmaAluno.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turmaAluno.entities.Turma;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
}