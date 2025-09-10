package com.dm.dm_on_time.domain.Salas.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dm.dm_on_time.application.dtos.SalaDTO;
import com.dm.dm_on_time.application.mapper.SalaMapper;
import com.dm.dm_on_time.domain.Salas.entity.Sala;
import com.dm.dm_on_time.domain.Salas.repository.SalaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SalaServices {

    private final SalaRepository salaRepository;

    public List<SalaDTO> getAllSalas() {
        List<Sala> salas = salaRepository.findAll();
        List<SalaDTO> salaDTOs = SalaMapper.listToDTO(salas);
        return salaDTOs;
    }

    public SalaDTO getOneSala(Long id) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sala não encontrada"));
        return SalaMapper.toDTO(sala);
    }

    public SalaDTO createSala(SalaDTO salaDTO) {

        Sala salaToSave = new Sala(null, salaDTO.nome(),salaDTO.descricao(), salaDTO.serie(), null, null);
        Sala salaSaved = salaRepository.save(salaToSave);
        if (salaSaved != null) {
            return salaDTO;
        }
        return null;
    }

    public SalaDTO updateSala(Long id, SalaDTO salaDTO) {
        Sala salaToUpdate = salaRepository.findById(id).orElseThrow(() -> new RuntimeException("Sala não encontrada"));
        salaToUpdate.updateSalaFromDTO(salaDTO);

        Sala salaUpdated = salaRepository.save(salaToUpdate);

        return SalaMapper.toDTO(salaUpdated);

    }

    public SalaDTO deleteSala(Long id) {
        Sala salaToDelete = salaRepository.findById(id).orElseThrow(() -> new RuntimeException("Sala não encontrada"));

        SalaDTO salaDeleted = SalaMapper.toDTO(salaToDelete);

        salaRepository.delete(salaToDelete);

        return salaDeleted;
    }

}
