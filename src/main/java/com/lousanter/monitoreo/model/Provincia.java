package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "provincia")
public class Provincia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "region_id")
    private Region region;
}