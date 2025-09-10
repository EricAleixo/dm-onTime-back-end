package com.dm.dm_on_time.presentation.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dm.dm_on_time.domain.Disciplina.entity.Disciplina;
import com.dm.dm_on_time.domain.Disciplina.services.DisciplinaService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/disciplinas")
@AllArgsConstructor
public class DisciplinaController {

    private DisciplinaService disciplinaService;
    
    @GetMapping
    public ResponseEntity<List<Disciplina>> getAllDisciplinas(){
        List<Disciplina> disciplinas = disciplinaService.getAllDisciplinas();
        return ResponseEntity.ok(disciplinas);
    }

    @PostMapping
    public ResponseEntity<Disciplina> createDisciplina(@RequestBody Disciplina disciplina){
        Disciplina disciplinaToSave = disciplinaService.createDisciplina(disciplina);
        return ResponseEntity.ok(disciplinaToSave);
    }
}
