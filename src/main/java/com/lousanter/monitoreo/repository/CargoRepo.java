package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CargoRepo extends JpaRepository<Cargo, Integer> {
}
