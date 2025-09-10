package com.dm.dm_on_time.domain.Aula.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dm.dm_on_time.domain.Aula.entity.Aula;
import com.dm.dm_on_time.domain.Salas.entity.Sala;

@Repository
public interface AulaRepository extends JpaRepository<Aula, Long>{
    Optional<Aula> findTopBySalaOrderByOrdemDesc(Sala sala);
}