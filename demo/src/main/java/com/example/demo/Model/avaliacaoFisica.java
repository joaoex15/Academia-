package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Table(name = "avaliacaoFisicas")
@Entity
public class avaliacaoFisica
{
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @Getter
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
    @Getter
    @Setter
    private LocalDateTime dataDaAvaliacao;
    @Getter
    @Setter
    private Double peso;
    @Getter
    @Setter
    private Double altura;
}
