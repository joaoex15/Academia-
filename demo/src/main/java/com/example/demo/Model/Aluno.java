package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Table(name = "Alunos")
@Entity
public class Aluno {
    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private String cpf;
    @Getter
    @Setter
    private String bairro;
    @Getter
    @Setter
    private LocalDate dataDeNascimento;
    @OneToOne(mappedBy = "aluno", cascade = CascadeType.ALL, orphanRemoval = true)
    private avaliacaoFisica avaliacaoFisica;
}
