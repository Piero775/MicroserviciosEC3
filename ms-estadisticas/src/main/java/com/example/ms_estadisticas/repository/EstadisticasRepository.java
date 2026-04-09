package com.example.ms_estadisticas.repository;

import com.example.ms_estadisticas.model.Estadisticas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstadisticasRepository extends JpaRepository<Estadisticas, Long> {
    Optional<Estadisticas> findByUsername(String username);
}