package com.dm.dm_on_time.application.mapper;

import java.util.ArrayList;
import java.util.List;

import com.dm.dm_on_time.application.dtos.AlunoDTO;
import com.dm.dm_on_time.application.dtos.AulaDTO;
import com.dm.dm_on_time.application.dtos.SalaDTO;
import com.dm.dm_on_time.domain.Salas.entity.Sala;

public class SalaMapper {

    public static SalaDTO toDTO(Sala sala) {        
        List<AlunoDTO> alunos = sala.getAlunos()
                .stream()
                .map(a -> new AlunoDTO(a.getId(), a.getNome(), a.getMatricula()))
                .toList();

        List<AulaDTO> aulas = sala.getAulas()
                .stream()
                .map(a -> new AulaDTO(
                        a.getId(), a.getData(), a.getDisciplina().getNome(), a.getOrdem()))
                .toList();

        return new SalaDTO(sala.getId(), sala.getNome(), sala.getDescricao() ,sala.getSerie(), alunos, aulas);
    }

    public static List<SalaDTO> listToDTO(List<Sala> salas) {
        List<SalaDTO> salasDtos = new ArrayList<>();
        for (Sala sala : salas) {
            SalaDTO salaDTO = toDTO(sala);
            salasDtos.add(salaDTO);
        }
        return salasDtos;
    }

}
