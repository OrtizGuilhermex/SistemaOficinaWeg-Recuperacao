package com.ctw.oficinaweg.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "ordem_servico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String equipamento;

    @Column
    private String defeito;

    @Column
    private String status = "ABERTA";

    @Column
    private String materiais;

    @Column
    private String laudo;

    @ManyToOne
    private Usuario professorResponsavel;

    @ElementCollection
    private List<Long> alunosEscalados = new ArrayList<>();

}
