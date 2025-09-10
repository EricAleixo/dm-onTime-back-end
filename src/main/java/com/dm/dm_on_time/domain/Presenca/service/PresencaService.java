package com.dm.dm_on_time.domain.Presenca.service;

import org.springframework.stereotype.Service;

import com.dm.dm_on_time.application.dtos.PresencaDTO;
import com.dm.dm_on_time.domain.Presenca.entity.Presenca;
import com.dm.dm_on_time.domain.Presenca.repository.PresencaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PresencaService {

    private final PresencaRepository presencaRepository;

    public PresencaDTO createPresenca(Presenca presenca) {
        presencaRepository.save(presenca);
        return new PresencaDTO(
                presenca.getId(),
                presenca.getStatus(),
                presenca.getObservacoes(),
                presenca.getAluno().getNome(),
                presenca.getAula().getOrdem());
    }
}
