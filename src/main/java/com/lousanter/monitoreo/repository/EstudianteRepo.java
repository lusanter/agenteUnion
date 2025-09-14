package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstudianteRepo extends JpaRepository<Estudiante, Integer> {

    // Buscar estudiante por DNI (retorna lista, porque podría haber duplicados en BD)
    List<Estudiante> findByDni(String dni);

}
