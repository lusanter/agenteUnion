package com.lousanter.monitoreo.repository;


import com.lousanter.monitoreo.model.PlanEstudios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanEstudiosRepo extends JpaRepository<PlanEstudios, Integer> {
}
