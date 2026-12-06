package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories;

import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.AlquilerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlquilerJpaRepository extends JpaRepository<AlquilerEntity, Long> {
    List<AlquilerEntity> findByActivoTrue();
}