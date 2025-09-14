package com.lousanter.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "region")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String nombre;
}