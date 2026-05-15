package com.example.demo.Controller;

import com.example.demo.Model.avaliacaoFisica;
import com.example.demo.Service.serviceAvaliacaoF;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacao")
public class controllerAvalacao {
    @Autowired
    private serviceAvaliacaoF avaliacaoF;
    @PostMapping
    public void creatAvalia(@RequestBody avaliacaoFisica avaliacaofisica){
        avaliacaoF.creatAvaliacao(avaliacaofisica);
    }
    @GetMapping
    public List<avaliacaoFisica> getAll(){
        return avaliacaoF.getAll();
    }
    @GetMapping("/{id}")
    public avaliacaoFisica getById(@PathVariable long id){
        return avaliacaoF.getById(id);
    }
    @PatchMapping("/{id}")
    public avaliacaoFisica Update(@PathVariable Long id,@RequestBody avaliacaoFisica avaliacaofisica){
        return avaliacaoF.updateById(id,avaliacaofisica);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id){
         avaliacaoF.deleteById(id);
    }
}
