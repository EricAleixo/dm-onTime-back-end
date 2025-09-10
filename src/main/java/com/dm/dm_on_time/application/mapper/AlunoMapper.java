package com.dm.dm_on_time.application.mapper;

import java.util.ArrayList;
import java.util.List;

import com.dm.dm_on_time.application.dtos.AlunoDTO;
import com.dm.dm_on_time.domain.Alunos.entity.Aluno;

public class AlunoMapper {
    
    public static AlunoDTO toDto(Aluno aluno){
        return new AlunoDTO(aluno.getId(), aluno.getNome(), aluno.getMatricula());
    }

    public static List<AlunoDTO> listToDto(List<Aluno> alunos){
        List<AlunoDTO> alunoDTOs = new ArrayList<>();
        for(Aluno aluno : alunos){
            AlunoDTO alunoDto = toDto(aluno);
            alunoDTOs.add(alunoDto);
        }
        return alunoDTOs;
    }

}
