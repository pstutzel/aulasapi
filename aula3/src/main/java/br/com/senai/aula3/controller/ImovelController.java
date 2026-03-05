package br.com.senai.aula3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.aula3.entity.Imovel;
import br.com.senai.aula3.entity.Proprietario;
import br.com.senai.aula3.repository.ImovelRepository;
import br.com.senai.aula3.repository.ProprietarioRepository;

@RestController
@RequestMapping("/imoveis")
public class ImovelController {
      @Autowired
    private ImovelRepository repository;
    
    @PostMapping
    public Imovel inserir(@RequestBody Imovel p){
        return repository.save(p);
    }
    
}

    

