package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "condiciones_laborales")
public class CondicionLaboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String nombre;
}