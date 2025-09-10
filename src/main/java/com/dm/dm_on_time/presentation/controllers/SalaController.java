package com.dm.dm_on_time.presentation.controllers;

import java.util.List;

import org.springframework.data.repository.query.Param;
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
import com.dm.dm_on_time.application.dtos.AulaDTO;
import com.dm.dm_on_time.application.dtos.PresencaDTO;
import com.dm.dm_on_time.application.dtos.SalaDTO;
import com.dm.dm_on_time.application.usecases.AdicionarAlunoNaSalaUseCase;
import com.dm.dm_on_time.application.usecases.AdicionarAulaNaSalaUseCase;
import com.dm.dm_on_time.application.usecases.AdicionarPresencaDoAlunoNaSala;
import com.dm.dm_on_time.domain.Salas.entity.Sala;
import com.dm.dm_on_time.domain.Salas.services.SalaServices;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/salas")
@AllArgsConstructor
public class SalaController {

    private final SalaServices salaServices;

    private final AdicionarAulaNaSalaUseCase adicionarAulaNaSalaUseCase;
    private final AdicionarAlunoNaSalaUseCase adicionarAlunoNaSalaUseCase;
    private final AdicionarPresencaDoAlunoNaSala adicionarPresencaDoAlunoNaSala;


    @GetMapping
    public ResponseEntity<List<SalaDTO>> getAllSalas() {
        List<SalaDTO> salas = salaServices.getAllSalas();
        return ResponseEntity.ok(salas);
    }

    @PostMapping
    public ResponseEntity<SalaDTO> createSala(@RequestBody SalaDTO sala) {
        SalaDTO salaCreated = salaServices.createSala(sala);
        return ResponseEntity.status(201).body(salaCreated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaDTO> getOneSala(@PathVariable Long id){
        SalaDTO sala = salaServices.getOneSala(id);
        return ResponseEntity.ok(sala);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalaDTO> updateSala(
            @PathVariable Long id,
            @RequestBody SalaDTO sala) {
        SalaDTO salaUpdated= salaServices.updateSala(id, sala);
        return ResponseEntity.status(201).body(salaUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SalaDTO> deleteSala(@PathVariable Long id) {
        SalaDTO salaDeleted = salaServices.deleteSala(id);
        return ResponseEntity.ok(salaDeleted);
    }

    @PostMapping("/{id}/aulas")
    public ResponseEntity<Sala> adicionarAulaNaSala(@PathVariable Long id, @RequestBody AulaDTO aulaDTO) {
        Sala sala = adicionarAulaNaSalaUseCase.execute(id, aulaDTO);
        return ResponseEntity.ok(sala);
    }

    @PostMapping("/{idSala}/alunos/{idAluno}")
    public ResponseEntity<SalaDTO> adicionarAlunoNaSala(
            @PathVariable Long idSala,
            @PathVariable Long idAluno
    ){
        SalaDTO sala = adicionarAlunoNaSalaUseCase.execute(idSala, idAluno);
        return ResponseEntity.ok(sala);
    }

    @PostMapping("/{salaId}/presenca")
    public ResponseEntity<?> adicionarPresencaDoAlunoNaSala(
        @PathVariable Long salaId,
        @Param("alunoId") Long alunoId,
        @Param("aulaId") Long aulaId
        ){
        PresencaDTO presenca = adicionarPresencaDoAlunoNaSala.execute(alunoId, salaId, aulaId);
        return ResponseEntity.ok(presenca);
    }

}
