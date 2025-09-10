package com.dm.dm_on_time.domain.Alunos.entity;

import java.util.List;

import com.dm.dm_on_time.application.dtos.AlunoDTO;
import com.dm.dm_on_time.domain.Presenca.entity.Presenca;
import com.dm.dm_on_time.domain.Salas.entity.Sala;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "alunos")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column()
    private String nome;

    @Column()
    private String matricula;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    @JsonIgnore
    private Sala sala;

    @OneToMany(mappedBy = "aluno")
    private List<Presenca> presencas;
    

    public Aluno(AlunoDTO alunoDTO){
        this.nome = alunoDTO.nome();
        this.matricula = alunoDTO.matricula();
    }

    public void converDTO(AlunoDTO alunoDTO){
        this.nome = alunoDTO.nome();
        this.matricula = alunoDTO.matricula();
    }
}
