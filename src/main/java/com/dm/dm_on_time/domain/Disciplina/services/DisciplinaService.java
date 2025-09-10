package com.dm.dm_on_time.domain.Disciplina.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dm.dm_on_time.domain.Disciplina.entity.Disciplina;
import com.dm.dm_on_time.domain.Disciplina.repository.DisciplinaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;

    public List<Disciplina> getAllDisciplinas(){
        return disciplinaRepository.findAll();
    }

    public Disciplina createDisciplina(Disciplina disciplina){
        return disciplinaRepository.save(disciplina);
    }

    public Disciplina getOneDisciplina(String nome){
        return disciplinaRepository.findByNome(nome).orElseThrow(() -> new RuntimeException("Não encontrado"));
    }

}
