package com.example.demo.Service;

import com.example.demo.Repository.repositoryAvaliacaoFisica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Model.avaliacaoFisica;
import java.util.List;

@Service
public class serviceAvaliacaoF {
    @Autowired
    private repositoryAvaliacaoFisica avaliacaoF;
    public void creatAvaliacao(avaliacaoFisica avaliacao){
        avaliacaoF.save(avaliacao);
    }
    public List<avaliacaoFisica> getAll(){
        return avaliacaoF.findAll();
    }
    public avaliacaoFisica getById(Long id){
        return avaliacaoF.findById(String.valueOf(id)).orElseThrow();
    }
    public avaliacaoFisica updateById(Long id,avaliacaoFisica avaliacao_atual){
       avaliacaoFisica avaliacao_old = avaliacaoF.findById(String.valueOf(id)).orElseThrow();
        if (avaliacao_atual.getDataDaAvaliacao()!=null){
            avaliacao_old.setDataDaAvaliacao(avaliacao_atual.getDataDaAvaliacao());}
        if (avaliacao_atual.getAltura() != null){
            avaliacao_old.setAltura(avaliacao_atual.getAltura());}
        if (avaliacao_atual.getPeso()!=null){
            avaliacao_old.setPeso(avaliacao_atual.getPeso());}
        avaliacaoF.save(avaliacao_old);
        return avaliacao_old;
    }
    public void deleteById(Long id){
        avaliacaoF.deleteById(String.valueOf(id));
    }

}
