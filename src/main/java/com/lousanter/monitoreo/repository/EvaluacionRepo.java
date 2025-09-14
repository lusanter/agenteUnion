package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluacionRepo extends JpaRepository<Evaluacion, Integer> {
}
