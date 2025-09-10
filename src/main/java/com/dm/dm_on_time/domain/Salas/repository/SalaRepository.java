package com.dm.dm_on_time.domain.Salas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dm.dm_on_time.domain.Salas.entity.Sala;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    
}
