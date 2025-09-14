package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "institucion")
@Data
public class Institucion {

    @Id
    private Integer id;

    private String codigoModular;
    private String nombre;
    private String tipoGestion;

    @ManyToOne
    @JoinColumn(name = "distrito_id")
    private Distrito distrito;
}