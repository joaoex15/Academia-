package com.example.demo.Service;

import com.example.demo.Model.Matricula;
import com.example.demo.Repository.repositoryMatricula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class serviceMatricula {

    @Autowired
    private repositoryMatricula matriculaR;

    public void createMatricula(Matricula matricula) {
        matriculaR.save(matricula);
    }

    public List<Matricula> getAll() {
        return matriculaR.findAll();
    }

    public Matricula getById(Long id) {
        return matriculaR.findById(String.valueOf(id)).orElseThrow();
    }

    public Matricula updateById(Long id, Matricula matricula_atual) {

        Matricula matricula_old = matriculaR.findById(String.valueOf(id)).orElseThrow();



        if (matricula_atual.getDataDaMatricula() != null) {
            matricula_old.setDataDaMatricula(matricula_atual.getDataDaMatricula());
        }

        matriculaR.save(matricula_old);
        return matricula_old;
    }

    public void deleteById(Long id) {
        matriculaR.deleteById(String.valueOf(id));
    }
}