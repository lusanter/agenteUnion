package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "personal")
public class Personal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String dni;
    private String nombres;
    private String apellidos;

    @ManyToOne
    @JoinColumn(name = "condicion_id")
    private CondicionLaboral condicion;

    private LocalDate fechaRegistro;
    private String celular;
    private String correo;
}
