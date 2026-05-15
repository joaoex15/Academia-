package com.example.demo.Controller;

import com.example.demo.Model.Aluno;
import com.example.demo.Service.serviceAluno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Aluno")
public class controllerALuno {
    @Autowired
    private serviceAluno serviceAluno;
    @GetMapping
    public List<Aluno> get_all(){
        return serviceAluno.getAll();
    }
    @GetMapping("/{id}")
    public Aluno getbyid(@PathVariable Long id  ){
        return serviceAluno.GetByid(id);
    }
    @DeleteMapping("/{id}")
    public void deleteAluno(@PathVariable Long id){
         serviceAluno.deleteById(id);
    }
    @PostMapping
    public void creat(@RequestBody Aluno aluno){
        serviceAluno.creatALuno(aluno);
    }
    @PatchMapping("/{id}")
    public Aluno update(@PathVariable Long id,@RequestBody Aluno aluno){
       return serviceAluno.updateAluno(id,aluno);
    }
}
