package com.example.demo.Controller;

import com.example.demo.Model.Matricula;
import com.example.demo.Service.serviceMatricula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matricula")
public class controllerMatricula {

    @Autowired
    private serviceMatricula matriculaS;

    @PostMapping
    public void create(@RequestBody Matricula matricula) {
        matriculaS.createMatricula(matricula);
    }

    @GetMapping
    public List<Matricula> getAll() {
        return matriculaS.getAll();
    }

    @GetMapping("/{id}")
    public Matricula getById(@PathVariable Long id) {
        return matriculaS.getById(id);
    }

    @PatchMapping("/{id}")
    public Matricula update(@PathVariable Long id,
                            @RequestBody Matricula matricula) {
        return matriculaS.updateById(id, matricula);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matriculaS.deleteById(id);
    }
}