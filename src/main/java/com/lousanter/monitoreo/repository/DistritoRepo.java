package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Distrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistritoRepo extends JpaRepository<Distrito, Integer> {
}
