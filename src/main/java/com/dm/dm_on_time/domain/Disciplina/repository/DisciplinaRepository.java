package com.dm.dm_on_time.domain.Disciplina.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dm.dm_on_time.domain.Disciplina.entity.Disciplina;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long>{
    Optional<Disciplina> findByNome(String nome);
}
