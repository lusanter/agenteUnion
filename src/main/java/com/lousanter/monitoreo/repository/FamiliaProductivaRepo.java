package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.FamiliaProductiva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FamiliaProductivaRepo extends JpaRepository<FamiliaProductiva, Integer> {
}
