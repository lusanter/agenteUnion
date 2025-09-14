package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "matricula")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "periodo_id")
    private PeriodoLectivo periodo;

    @ManyToOne
    @JoinColumn(name = "institucion_id")
    private Institucion institucion;

    private String cicloRelativo;
    private String estadoMatricula;
    private String estadoPeriodo;
    private LocalDate fechaIngreso;

    @ManyToOne
    @JoinColumn(name = "programa_estudios_id")
    private ProgramaEstudios programaEstudios;
}