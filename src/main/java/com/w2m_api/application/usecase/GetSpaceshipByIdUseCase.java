package com.w2m_api.application.usecase;

import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.adapter.SpaceshipRepositoryAdapter;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetSpaceshipByIdUseCase {
    private final SpaceshipRepositoryAdapter spaceshipRepositoryAdapter;

    public GetSpaceshipByIdUseCase(SpaceshipRepositoryAdapter spaceshipRepositoryAdapter) {
        this.spaceshipRepositoryAdapter = spaceshipRepositoryAdapter;
    }

    @Cacheable(value = "spaceships", key = "#id")
    public SpaceshipDomain execute(Long id) {
        SpaceshipDomain spaceship = spaceshipRepositoryAdapter.findById(id);
        if (spaceship == null) {
            throw new SpaceshipNotFoundException("Nave no encontrada con id: " + id);
        }
        return spaceship;
    }
}

