package com.dm.dm_on_time.application.dtos;

import java.util.List;

public record SalaDTO(Long id, String nome,String descricao, Integer serie, List<AlunoDTO> alunos, List<AulaDTO> aulas) {
}
