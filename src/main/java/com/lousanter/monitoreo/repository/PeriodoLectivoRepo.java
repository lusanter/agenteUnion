package com.lousanter.monitoreo.repository;


import com.lousanter.monitoreo.model.PeriodoLectivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeriodoLectivoRepo extends JpaRepository<PeriodoLectivo, Integer> {
}
