package com.dm.dm_on_time.domain.Alunos.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dm.dm_on_time.application.dtos.AlunoDTO;
import com.dm.dm_on_time.application.mapper.AlunoMapper;
import com.dm.dm_on_time.domain.Alunos.entity.Aluno;
import com.dm.dm_on_time.domain.Alunos.repository.AlunoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public List<AlunoDTO> getAllAlunos() {
        List<Aluno> alunos = alunoRepository.findAll();
        return AlunoMapper.listToDto(alunos);
    }

    public Aluno getOneAluno(Long id){
        return alunoRepository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
    }

    public Aluno getByIdAndSala(Long id, Long salaId){
        return alunoRepository.findByIdAndSala(id, salaId).orElseThrow(() -> new RuntimeException("Alu não pertence a sala"));
    }

    public AlunoDTO createAluno(AlunoDTO alunodDTO) {
        Aluno aluno = new Aluno(alunodDTO);
        aluno = alunoRepository.save(aluno);

        return alunodDTO;
    }

    public AlunoDTO updateAluno(Long idAluno, AlunoDTO alunoDTO) {
        Aluno alunoExistente = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Não encontrado"));
        alunoExistente.converDTO(alunoDTO);

        alunoRepository.save(alunoExistente);

        return alunoDTO;
    }

    public AlunoDTO deleteAluno(Long idAluno) {
        Aluno alunoExistente = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Não encontrado"));

        alunoRepository.delete(alunoExistente);

        return new AlunoDTO(
                alunoExistente.getId(),
                alunoExistente.getNome(),
                alunoExistente.getMatricula());
    }

}