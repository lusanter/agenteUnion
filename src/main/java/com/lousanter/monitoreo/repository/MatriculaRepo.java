package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatriculaRepo extends JpaRepository<Matricula, Integer> {

    @Query("SELECT m FROM Matricula m INNER JOIN m.estudiante e WHERE e.dni = :dni")
    List<Matricula> findByDniEstudiante(@Param("dni") String dni);
}
