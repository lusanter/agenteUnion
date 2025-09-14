package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotaRepo extends JpaRepository<Nota, Integer> {
    String findByEstudiante_Dni(String estudianteDni);
}
