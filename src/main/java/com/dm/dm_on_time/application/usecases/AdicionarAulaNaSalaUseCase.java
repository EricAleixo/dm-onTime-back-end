package com.dm.dm_on_time.application.usecases;


import org.springframework.stereotype.Service;

import com.dm.dm_on_time.application.dtos.AulaDTO;
import com.dm.dm_on_time.domain.Aula.entity.Aula;
import com.dm.dm_on_time.domain.Aula.repository.AulaRepository;
import com.dm.dm_on_time.domain.Disciplina.entity.Disciplina;
import com.dm.dm_on_time.domain.Disciplina.services.DisciplinaService;
import com.dm.dm_on_time.domain.Salas.entity.Sala;
import com.dm.dm_on_time.domain.Salas.repository.SalaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdicionarAulaNaSalaUseCase {

    private final SalaRepository salaRepository;
    private final AulaRepository aulaRepository;

    private final DisciplinaService disciplinaService;

    public Sala execute(Long salaId, AulaDTO aulaDTO) {

        Disciplina disciplina = disciplinaService.getOneDisciplina(aulaDTO.disciplina());

        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() -> new RuntimeException("Sala não encontrada"));

        Integer ultimaOrdem = aulaRepository.findTopBySalaOrderByOrdemDesc(sala)
                .map(Aula::getOrdem)
                .orElse(0);

        Integer novaOrdem = ultimaOrdem + 1;

        Aula aula = new Aula(null, aulaDTO.data(), novaOrdem, disciplina, sala, null);
        
        aulaRepository.save(aula);

        sala.getAulas().add(aula);

        return sala;
    }
}
