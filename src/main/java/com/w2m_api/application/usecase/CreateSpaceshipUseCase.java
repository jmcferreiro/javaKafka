package com.w2m_api.application.usecase;

import com.w2m_api.infraestructure.exception.DatabaseException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.adapter.SpaceshipRepositoryAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateSpaceshipUseCase {
    private final SpaceshipRepositoryAdapter spaceshipRepositoryAdapter;

    @Autowired
    public CreateSpaceshipUseCase(SpaceshipRepositoryAdapter spaceshipRepositoryAdapter) {
        this.spaceshipRepositoryAdapter = spaceshipRepositoryAdapter;
    }

    public SpaceshipDomain execute(SpaceshipDomain spaceshipDomain) {
        return spaceshipRepositoryAdapter.save(spaceshipDomain);
    }
}
