package com.dm.dm_on_time.domain.Salas.entity;

import java.util.ArrayList;
import java.util.List;

import com.dm.dm_on_time.application.dtos.SalaDTO;
import com.dm.dm_on_time.domain.Alunos.entity.Aluno;
import com.dm.dm_on_time.domain.Aula.entity.Aula;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "salas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Sala {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column()
    private String descricao;

    @Column(nullable = false)
    private Integer serie;

    @OneToMany(mappedBy = "sala", cascade = CascadeType.ALL)
    private List<Aluno> alunos = new ArrayList<>();

    @OneToMany(mappedBy = "sala", cascade = CascadeType.ALL)
    private List<Aula> aulas = new ArrayList<>();

    public void updateSalaFromDTO(SalaDTO salaDTO){
        this.nome = salaDTO.nome();
        this.serie = salaDTO.serie();
    }

}
