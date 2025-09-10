package com.dm.dm_on_time.domain.Presenca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dm.dm_on_time.domain.Presenca.entity.Presenca;

public interface PresencaRepository extends JpaRepository<Presenca, Long>{
    
}