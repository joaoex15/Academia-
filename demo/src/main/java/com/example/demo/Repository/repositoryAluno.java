package com.example.demo.Repository;

import com.example.demo.Model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repositoryAluno extends JpaRepository<Aluno, String> {
}
