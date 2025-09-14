package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "familia_productiva")
public class FamiliaProductiva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String codigo;
    private String nombre;
}