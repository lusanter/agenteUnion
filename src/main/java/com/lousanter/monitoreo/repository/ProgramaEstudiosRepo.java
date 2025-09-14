package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.ProgramaEstudios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgramaEstudiosRepo  extends JpaRepository<ProgramaEstudios, Integer> {
    String findByNombreContainingIgnoreCase(String nombre);
}
