package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface AsignacionRepo extends JpaRepository<Asignacion, Integer> {

    @Query("SELECT c.nombre, p.nombres, pe.nombre " +
            "FROM Asignacion a " +
            "JOIN a.cargo c " +
            "JOIN a.personal p " +
            "JOIN a.periodo pe")
    Set<Object[]> obtenerCargoPersonalPeriodo();

    @Query("SELECT distinct c.nombre, p.nombres, p.apellidos, pe.nombre " +
            "FROM Asignacion a " +
            "JOIN a.cargo c " +
            "JOIN a.personal p " +
            "JOIN a.periodo pe " +
            "WHERE c.nombre = 'DIRECTOR GENERAL'")
    Set<Object[]> obtenerDirectoresPorPeriodo();

    @Query("SELECT distinct c.nombre, p.nombres, pe.nombre " +
            "FROM Asignacion a " +
            "JOIN a.cargo c " +
            "JOIN a.personal p " +
            "JOIN a.periodo pe " +
            "WHERE c.nombre = 'DOCENTE'")
    Set<Object[]> obtenerDocentesPorPeriodo();


    @Query("SELECT distinct c.nombre, p.nombres, pe.nombre " +
            "FROM Asignacion a " +
            "JOIN a.cargo c " +
            "JOIN a.personal p " +
            "JOIN a.periodo pe " +
            "WHERE c.nombre = 'SECRETARIO ACADÉMICO'")
    Set<Object[]> obtenerSecretariosPorPeriodo();








}
