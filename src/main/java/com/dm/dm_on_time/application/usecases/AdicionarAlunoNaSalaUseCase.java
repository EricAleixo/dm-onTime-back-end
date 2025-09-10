package com.dm.dm_on_time.application.usecases;

import com.dm.dm_on_time.domain.Alunos.services.AlunoService;
import org.springframework.stereotype.Service;

import com.dm.dm_on_time.application.dtos.AlunoDTO;
import com.dm.dm_on_time.application.dtos.SalaDTO;
import com.dm.dm_on_time.application.mapper.SalaMapper;
import com.dm.dm_on_time.domain.Alunos.entity.Aluno;
import com.dm.dm_on_time.domain.Salas.entity.Sala;
import com.dm.dm_on_time.domain.Salas.repository.SalaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdicionarAlunoNaSalaUseCase {

    private final SalaRepository salaRepository;
    private final AlunoService alunoService;
    
    public SalaDTO execute(Long idSala, Long idAluno) {

        Sala sala = salaRepository.findById(idSala)
            .orElseThrow(() -> new RuntimeException("Sala não encontrada"));

        Aluno aluno = alunoService.getOneAluno(idAluno);

        aluno.setSala(sala);
        sala.getAlunos().add(aluno);

        sala = salaRepository.save(sala);
        return SalaMapper.toDTO(sala);

    }    
}
