package com.dm.dm_on_time.domain.Presenca.entity;

import com.dm.dm_on_time.domain.Alunos.entity.Aluno;
import com.dm.dm_on_time.domain.Aula.entity.Aula;
import com.dm.dm_on_time.domain.enums.PresencaStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "presenca")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Presenca {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    
    @Enumerated(EnumType.STRING)
    private PresencaStatus status;
    
    @Column()
    private String observacoes;
    
    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "aula_id") 
    private Aula aula;
}
