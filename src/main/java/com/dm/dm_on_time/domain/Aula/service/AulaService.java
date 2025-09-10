package com.dm.dm_on_time.domain.Aula.service;

import org.springframework.stereotype.Service;

import com.dm.dm_on_time.domain.Aula.entity.Aula;
import com.dm.dm_on_time.domain.Aula.repository.AulaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AulaService{

    private final AulaRepository aulaRepository;

    public Aula createAula(Aula aula){
        return aulaRepository.save(aula);
    }

    public Aula getOneAula(Long id){
        return aulaRepository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
    }

}