package com.w2m_api.application.usecase;

import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.adapter.SpaceshipRepositoryAdapter;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UpdateSpaceshipUseCase {

    private final SpaceshipRepositoryAdapter spaceshipRepositoryAdapter;

    public UpdateSpaceshipUseCase(SpaceshipRepositoryAdapter spaceshipRepositoryAdapter) {
        this.spaceshipRepositoryAdapter = spaceshipRepositoryAdapter;
    }

    @CacheEvict(value = "spaceships", key = "#id")
    public SpaceshipDomain updateSpaceship(Long id, SpaceshipDomain updatedSpaceship) {
        System.out.println("Estamos en el caso de uso ahora");
        System.out.println("Seguimos haciendo el update de la nave....");
        System.out.println("Tenemos este id: " + id);
        System.out.println("He recibido este objeto para modificar: " + updatedSpaceship);

        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        SpaceshipDomain existingSpaceship = spaceshipRepositoryAdapter.findById(id);

        if (existingSpaceship == null) {
            throw new SpaceshipNotFoundException("Nave no encontrada con id: " + id);
        }
        SpaceshipDomain spaceshipToUpdate = new SpaceshipDomain(
                id,
                updatedSpaceship.name(),
                updatedSpaceship.pelicula()
        );

        System.out.println("Con el id que me has pasado he encontrado esta nava" + existingSpaceship);
        System.out.println("Y ahora vamos a actualizarla por: " + spaceshipToUpdate);
        return spaceshipRepositoryAdapter.update(spaceshipToUpdate);
    }
}
