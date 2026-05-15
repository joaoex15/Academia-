package com.example.demo.Service;

import com.example.demo.Model.Aluno;
import com.example.demo.Repository.repositoryAluno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.List;

@Service
public class serviceAluno  {
    @Autowired
    private repositoryAluno repository;
    public List<Aluno> getAll(){
        List<Aluno>  Alunos =  repository.findAll();
        return Alunos;
    }
    public Aluno GetByid(Long id){
        return repository.findById(String.valueOf(id)).orElseThrow();
    }
    public void creatALuno(Aluno aluno){
        repository.save(aluno);
    }
    public void deleteById(Long id){
        repository.deleteById(String.valueOf(id));
    }
    public Aluno updateAluno(Long id, Aluno aluno){

        Aluno alunoOld = repository.findById(String.valueOf(id)).orElseThrow();

        if(aluno.getName() != null)
            alunoOld.setName(aluno.getName());

        if(aluno.getCpf() != null)
            alunoOld.setCpf(aluno.getCpf());

        if(aluno.getBairro() != null)
            alunoOld.setBairro(aluno.getBairro());

        if(aluno.getDataDeNascimento() != null)
            alunoOld.setDataDeNascimento(aluno.getDataDeNascimento());
        repository.save(alunoOld);
        return alunoOld ;
    }
}
