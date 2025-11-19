package com.w2m_api.application.usecase;

import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.adapter.SpaceshipRepositoryAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteSpaceshipByUseCase {

    private final SpaceshipRepositoryAdapter spaceshipRepositoryAdapter;

    @Autowired
    public DeleteSpaceshipByUseCase(SpaceshipRepositoryAdapter spaceshipRepositoryAdapter) {
        this.spaceshipRepositoryAdapter = spaceshipRepositoryAdapter;
    }

    /*public void execute(Long id) {
        spaceshipRepositoryAdapter.deleteById(id);
    }*/

    public void execute(Long id) {
        SpaceshipDomain spaceship = spaceshipRepositoryAdapter.findById(id);
        spaceshipRepositoryAdapter.deleteById(id);
    }
}
