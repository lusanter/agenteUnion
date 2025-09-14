package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "programa_estudios")
public class ProgramaEstudios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "institucion_id")
    private Institucion institucion;

    @ManyToOne
    @JoinColumn(name = "familia_id")
    private FamiliaProductiva familia;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private     PlanEstudios plan;
}