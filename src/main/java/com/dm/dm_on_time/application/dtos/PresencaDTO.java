package com.dm.dm_on_time.application.dtos;

import com.dm.dm_on_time.domain.enums.PresencaStatus;

public record PresencaDTO(Long id, PresencaStatus status, String obvervacoes, String aluno, Integer aulaOrdem) {

}
