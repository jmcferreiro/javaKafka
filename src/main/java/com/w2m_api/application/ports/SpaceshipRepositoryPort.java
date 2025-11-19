package com.w2m_api.application.ports;

import com.w2m_api.domain.model.SpaceshipDomain;

import java.util.List;
import java.util.Optional;

public interface SpaceshipRepositoryPort {

    SpaceshipDomain findById(Long id);
    List<SpaceshipDomain> findAll(int page, int size);
    SpaceshipDomain createSpaceship(SpaceshipDomain spaceshipDomain);
    SpaceshipDomain updateSpaceship(Long id, SpaceshipDomain updatedSpaceship);
    void deleteById(Long id);
    List<SpaceshipDomain> findByNameContaining(String name);
}
