package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Table(name = "Matriculas")
@Entity
public class Matricula {
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Getter
    @OneToOne
    @JoinColumn(name = "aluno_id", unique = true)
    private Aluno aluno;
    @Getter
    @Setter
    private LocalDateTime dataDaMatricula;
}
