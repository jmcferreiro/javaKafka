package com.w2m_api.infraestructure.database.adapter;

import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.entity.SpaceshipEntity;
import com.w2m_api.infraestructure.database.repository.SpaceshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class  SpaceshipRepositoryAdapter {

    private final SpaceshipRepository spaceshipRepository;

    @Autowired
    public SpaceshipRepositoryAdapter(SpaceshipRepository spaceshipRepository) {
        this.spaceshipRepository = spaceshipRepository;
    }

    public SpaceshipDomain findById(Long id) {
        return spaceshipRepository.findById(id)
                .map(entity -> new SpaceshipDomain(entity.getId(), entity.getName(), entity.getPelicula()))
                .orElseThrow(() -> new SpaceshipNotFoundException("Nave no encontrada con el id: " + id));
    }

    public List<SpaceshipDomain> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SpaceshipEntity> spaceshipPage = spaceshipRepository.findAll(pageable);
        return spaceshipPage.getContent()
                .stream()
                .map(entity -> new SpaceshipDomain(entity.getId(), entity.getName(), entity.getPelicula()))
                .collect(Collectors.toList());
    }

    public SpaceshipDomain save(SpaceshipDomain spaceshipDomain) {
        SpaceshipEntity entity = new SpaceshipEntity(spaceshipDomain.name(), spaceshipDomain.pelicula());
        SpaceshipEntity savedEntity = spaceshipRepository.save(entity);
        return new SpaceshipDomain(savedEntity.getId(), savedEntity.getName(), savedEntity.getPelicula ());
    }

    public SpaceshipDomain update(SpaceshipDomain spaceshipDomain){
        SpaceshipEntity entity = new SpaceshipEntity(
                spaceshipDomain.id(),
                spaceshipDomain.name(),
                spaceshipDomain.pelicula()
        );

        SpaceshipEntity savedEntity = spaceshipRepository.save(entity);

        return new SpaceshipDomain(
                savedEntity.getId(),
                savedEntity.getName(),
                savedEntity.getPelicula()
        );
    }

    public void deleteById(Long id) {
      spaceshipRepository.deleteById(id);
    }

    public List<SpaceshipDomain> findByNameContaining(String name) {
        return spaceshipRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(entity -> new SpaceshipDomain(entity.getId(), entity.getName(), entity.getPelicula()))
                .collect(Collectors.toList());
    }
}
