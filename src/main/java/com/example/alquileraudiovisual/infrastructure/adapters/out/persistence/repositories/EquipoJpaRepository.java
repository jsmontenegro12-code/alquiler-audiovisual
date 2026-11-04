package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories;

import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.EquipoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoJpaRepository extends JpaRepository<EquipoEntity, Long> {
    List<EquipoEntity> findByActivoTrue();
    List<EquipoEntity> findByCategoriaIdAndActivoTrue(Long categoriaId);
}