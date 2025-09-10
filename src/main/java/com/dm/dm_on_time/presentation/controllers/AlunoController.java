package com.dm.dm_on_time.presentation.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dm.dm_on_time.application.dtos.AlunoDTO;
import com.dm.dm_on_time.domain.Alunos.services.AlunoService;

import lombok.AllArgsConstructor;

@RestController()
@RequestMapping("alunos")
@AllArgsConstructor
public class AlunoController {
    
    private final AlunoService alunoService;

    @GetMapping
    public ResponseEntity<List<AlunoDTO>> getAllAlunos(){
        List<AlunoDTO> alunos = alunoService.getAllAlunos();
        return ResponseEntity.ok(alunos);
    }

    @PostMapping
    public ResponseEntity<AlunoDTO> createAluno(
        @RequestBody AlunoDTO alunoDTO
    ){
        AlunoDTO alunoSave = alunoService.createAluno(alunoDTO);
        return ResponseEntity.status(201).body(alunoSave);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAluno(
        @RequestBody AlunoDTO alunodDTO,
        @PathVariable Long id
    ){
        AlunoDTO alunoAtualizado = alunoService.updateAluno(id, alunodDTO);
        return ResponseEntity.ok(alunoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAluno(
        @PathVariable Long id
    ){
        AlunoDTO alunoDeletado = alunoService.deleteAluno(id);
        return ResponseEntity.ok(alunoDeletado);
    }

}
