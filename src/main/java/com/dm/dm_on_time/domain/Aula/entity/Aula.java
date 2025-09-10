package com.dm.dm_on_time.domain.Aula.entity;

import java.util.Date;
import java.util.List;

import com.dm.dm_on_time.domain.Disciplina.entity.Disciplina;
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
@Table(name = "aulas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Date data;

    @Column(nullable = false)
    private Integer ordem;

    @ManyToOne(optional = false)
    @JoinColumn(name = "disciplina_id", nullable = false)
    private Disciplina disciplina;

    @ManyToOne()
    @JoinColumn(name = "sala_id")
    @JsonIgnore
    private Sala sala;

    @OneToMany(mappedBy = "aula")
    private List<Presenca> presencas;

}
