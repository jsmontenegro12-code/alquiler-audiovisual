package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories;

import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaJpaRepository extends JpaRepository<CategoriaEntity, Long> {
    List<CategoriaEntity> findByActivoTrue();
}