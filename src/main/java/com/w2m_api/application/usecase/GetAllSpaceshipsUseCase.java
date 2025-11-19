package com.w2m_api.application.usecase;

import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.adapter.SpaceshipRepositoryAdapter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllSpaceshipsUseCase {
    private final SpaceshipRepositoryAdapter spaceshipRepositoryAdapter;

    public GetAllSpaceshipsUseCase(SpaceshipRepositoryAdapter spaceshipRepositoryAdapter) {
        this.spaceshipRepositoryAdapter = spaceshipRepositoryAdapter;
    }

    public List<SpaceshipDomain> execute(int page, int size) {
        return spaceshipRepositoryAdapter.findAll(page, size);
    }
}

