package com.dm.dm_on_time.domain.Alunos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.dm.dm_on_time.domain.Alunos.entity.Aluno;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    @Query("SELECT a FROM Aluno a " +
    "WHERE a.id = :id AND a.sala.id = :salaId")
    Optional<Aluno> findByIdAndSala(
        @Param("id") Long id,
        @Param("salaId") Long salaId
    );
    
} 