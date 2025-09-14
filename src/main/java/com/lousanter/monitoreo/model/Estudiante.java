package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "estudiante")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String dni;
    private String nombres;
    private LocalDate fechaNacimiento;
    private String genero;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String correo;
    private String celular;
    private String lenguaMaterna;
}