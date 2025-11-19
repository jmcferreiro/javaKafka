package com.w2m_api.application.services;

import com.w2m_api.infraestructure.exception.DatabaseException;
import com.w2m_api.application.exception.ServiceException;
import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.application.ports.SpaceshipRepositoryPort;
import com.w2m_api.application.usecase.*;
import com.w2m_api.domain.model.SpaceshipDomain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SpaceshipService implements SpaceshipRepositoryPort {

    private final CreateSpaceshipUseCase createUseCase;
    private final GetAllSpaceshipsUseCase getAllSpaceshipsUseCase;
    private final GetSpaceshipByIdUseCase getSpaceshipByIdUseCase;
    private final UpdateSpaceshipUseCase updateSpaceshipUseCase;
    private final DeleteSpaceshipByUseCase deleteSpaceshipByUseCase;
    private final SearchSpaceshipsByNameUseCase searchSpaceshipsByNameUseCase;

    @Autowired
    SpaceshipService(
            CreateSpaceshipUseCase createUseCase,
            GetAllSpaceshipsUseCase getAllSpaceshipsUseCase,
            GetSpaceshipByIdUseCase getSpaceshipByIdUseCase,
            UpdateSpaceshipUseCase updateSpaceshipUseCase,
            DeleteSpaceshipByUseCase deleteSpaceshipByUseCase,
            SearchSpaceshipsByNameUseCase searchSpaceshipsByNameUseCase
    ){
        this.createUseCase = createUseCase;
        this.getAllSpaceshipsUseCase = getAllSpaceshipsUseCase;
        this.getSpaceshipByIdUseCase = getSpaceshipByIdUseCase;
        this.updateSpaceshipUseCase = updateSpaceshipUseCase;
        this.deleteSpaceshipByUseCase = deleteSpaceshipByUseCase;
        this.searchSpaceshipsByNameUseCase = searchSpaceshipsByNameUseCase;
    }

    public SpaceshipDomain findById(Long id) {
        try {
            return getSpaceshipByIdUseCase.execute(id);
        } catch (Exception e) {
            throw new ServiceException("Error al obtener la nave con id: " + id, e);
        }
    }

    public List<SpaceshipDomain> findAll(int page, int size) {
        try {
            return getAllSpaceshipsUseCase.execute(page, size);
        } catch (Exception e) {
            throw new ServiceException("Error al obtener las naves", e);
        }
    }

    public SpaceshipDomain createSpaceship(SpaceshipDomain spaceshipDomain) {
        try {
            return createUseCase.execute(spaceshipDomain);
        } catch (DataAccessException e) {
            throw new DatabaseException("Error al crear la nave en la base de datos", e);
        } catch (Exception e) {
            throw new ServiceException("Error inesperado al crear la nave", e);
        }
    }

    public SpaceshipDomain updateSpaceship(Long id, SpaceshipDomain updatedSpaceship) {
        try {
            System.out.println("Estamos en el servicio...");
            System.out.println("Vamos a actualizar la nave con id:" + id);
            System.out.println("Vamos a modificarla por: " + updatedSpaceship);
            return updateSpaceshipUseCase.updateSpaceship(id, updatedSpaceship);
        } catch (SpaceshipNotFoundException e) {
            throw new ServiceException("Nave no encontrada para actualizar", e);
        } catch (Exception e) {
            throw new ServiceException("Error inesperado al actualizar la nave", e);
        }
    }

    public void deleteById(Long id) {
        try {
            deleteSpaceshipByUseCase.execute(id);
        } catch (SpaceshipNotFoundException e) {
            throw new ServiceException("Nave no encontrada para eliminar", e);
        } catch (Exception e) {
            throw new ServiceException("Error inesperado al eliminar la nave", e);
        }
    }

    public List<SpaceshipDomain> findByNameContaining(String name) {
        try {
            return searchSpaceshipsByNameUseCase.execute(name);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar naves por nombre", e);
        }
    }

}
