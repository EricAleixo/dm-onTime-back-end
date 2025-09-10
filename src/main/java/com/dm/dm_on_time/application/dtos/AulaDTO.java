package com.dm.dm_on_time.application.dtos;

import java.util.Date;


public record AulaDTO(Long id, Date data, String disciplina, Integer ordem) {}
