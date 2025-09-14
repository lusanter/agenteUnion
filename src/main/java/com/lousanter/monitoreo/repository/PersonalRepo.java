package com.lousanter.monitoreo.repository;

import com.lousanter.monitoreo.model.Personal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonalRepo extends JpaRepository<Personal, Integer> {

    // Buscar personal por DNI
    Optional<Personal> findByDni(String dni);

}
