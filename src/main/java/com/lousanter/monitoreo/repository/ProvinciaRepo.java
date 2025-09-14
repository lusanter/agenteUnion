package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProvinciaRepo extends JpaRepository<Provincia, Integer> {
}
