package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories;

import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {
    List<ClienteEntity> findByActivoTrue();
}