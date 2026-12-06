package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence;

import com.example.alquileraudiovisual.application.ports.out.AlquilerRepository;
import com.example.alquileraudiovisual.application.ports.out.CategoriaRepository;
import com.example.alquileraudiovisual.application.ports.out.ClienteRepository;
import com.example.alquileraudiovisual.application.ports.out.EquipoRepository;
import com.example.alquileraudiovisual.domain.models.Alquiler;
import com.example.alquileraudiovisual.domain.models.Categoria;
import com.example.alquileraudiovisual.domain.models.Cliente;
import com.example.alquileraudiovisual.domain.models.Equipo;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.AlquilerEntity;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.CategoriaEntity;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.ClienteEntity;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.EquipoEntity;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers.AlquilerEntityMapper;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers.CategoriaEntityMapper;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers.ClienteEntityMapper;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers.EquipoEntityMapper;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories.AlquilerJpaRepository;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories.CategoriaJpaRepository;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories.ClienteJpaRepository;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories.EquipoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PostgresqlAdapter implements ClienteRepository, CategoriaRepository, EquipoRepository, AlquilerRepository {

    private final ClienteJpaRepository clienteJpaRepository;
    private final ClienteEntityMapper clienteEntityMapper;

    private final CategoriaJpaRepository categoriaJpaRepository;
    private final CategoriaEntityMapper categoriaEntityMapper;

    private final EquipoJpaRepository equipoJpaRepository;
    private final EquipoEntityMapper equipoEntityMapper;

    private final AlquilerJpaRepository alquilerJpaRepository;
    private final AlquilerEntityMapper alquilerEntityMapper;

    // --- Métodos de Cliente ---
    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = clienteEntityMapper.toEntity(cliente);
        ClienteEntity savedEntity = clienteJpaRepository.save(entity);
        return clienteEntityMapper.toDomain(savedEntity);
    }

    @Override
    public List<Cliente> findActive() {
        return clienteEntityMapper.toDomainList(clienteJpaRepository.findByActivoTrue());
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return clienteJpaRepository.findById(id).map(clienteEntityMapper::toDomain);
    }

    // --- Métodos de Categoria ---
    @Override
    public Categoria save(Categoria categoria) {
        CategoriaEntity entity = categoriaEntityMapper.toEntity(categoria);
        CategoriaEntity savedEntity = categoriaJpaRepository.save(entity);
        return categoriaEntityMapper.toDomain(savedEntity);
    }

    @Override
    public List<Categoria> findActiveCategorias() {
        return categoriaEntityMapper.toDomainList(categoriaJpaRepository.findByActivoTrue());
    }

    @Override
    public Optional<Categoria> findCategoriaById(Long id) {
        return categoriaJpaRepository.findById(id).map(categoriaEntityMapper::toDomain);
    }

    // --- Métodos de Equipo ---
    @Override
    public Equipo save(Equipo equipo) {
        EquipoEntity entity = equipoEntityMapper.toEntity(equipo);
        EquipoEntity savedEntity = equipoJpaRepository.save(entity);
        return equipoEntityMapper.toDomain(savedEntity);
    }

    @Override
    public List<Equipo> findActiveEquipos() {
        return equipoEntityMapper.toDomainList(equipoJpaRepository.findByActivoTrue());
    }

    @Override
    public Optional<Equipo> findEquipoById(Long id) {
        return equipoJpaRepository.findById(id).map(equipoEntityMapper::toDomain);
    }

    @Override
    public List<Equipo> findByCategoriaId(Long categoriaId) {
        return equipoEntityMapper.toDomainList(equipoJpaRepository.findByCategoriaIdAndActivoTrue(categoriaId));
    }

    // --- Métodos de Alquiler ---
    @Override
    public Alquiler save(Alquiler alquiler) {
        AlquilerEntity entity = alquilerEntityMapper.toEntity(alquiler);
        AlquilerEntity savedEntity = alquilerJpaRepository.save(entity);
        return alquilerEntityMapper.toDomain(savedEntity);
    }

    @Override
    public List<Alquiler> findActiveAlquileres() {
        return alquilerEntityMapper.toDomainList(alquilerJpaRepository.findByActivoTrue());
    }

    @Override
    public Optional<Alquiler> findAlquilerById(Long id) {
        return alquilerJpaRepository.findById(id).map(alquilerEntityMapper::toDomain);
    }
}