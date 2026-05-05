package com.turmaAluno.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cidade;
    private String email;
    private String nome;
    private String ra;
    private Double renda;
    private String telefone;

    @ManyToOne
    @JoinColumn(name = "id_turma")
    private Turma turma;
}