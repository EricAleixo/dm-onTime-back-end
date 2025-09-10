package com.dm.dm_on_time.application.usecases;

import org.springframework.stereotype.Service;

import com.dm.dm_on_time.application.dtos.PresencaDTO;
import com.dm.dm_on_time.domain.Alunos.entity.Aluno;
import com.dm.dm_on_time.domain.Alunos.services.AlunoService;
import com.dm.dm_on_time.domain.Aula.entity.Aula;
import com.dm.dm_on_time.domain.Aula.service.AulaService;
import com.dm.dm_on_time.domain.Presenca.entity.Presenca;
import com.dm.dm_on_time.domain.Presenca.service.PresencaService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdicionarPresencaDoAlunoNaSala {

    private final AlunoService alunoService;
    private final AulaService aulaService;

    private final PresencaService presencaService;

    public PresencaDTO execute(Long alunoId, Long salaId, Long aulaId) {

        Aluno aluno = alunoService.getByIdAndSala(alunoId, salaId);
        Aula aula = aulaService.getOneAula(aulaId);

        Presenca presenca = new Presenca();
        presenca.setAluno(aluno);
        presenca.setAula(aula);

        return presencaService.createPresenca(presenca);
    }
}
