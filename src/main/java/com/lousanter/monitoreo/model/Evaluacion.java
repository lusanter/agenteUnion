package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "evaluacion")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "programa_id")
    private ProgramaEstudios programa;

    private String turno;

    @ManyToOne
    @JoinColumn(name = "unidad_didactica_id")
    private UnidadDidactica unidadDidactica;
}