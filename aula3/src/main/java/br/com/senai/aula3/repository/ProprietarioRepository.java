package br.com.senai.aula3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.aula3.entity.Proprietario;

public interface ProprietarioRepository extends JpaRepository<Proprietario , Long> {
    
}
