package com.w2m_api;

import com.w2m_api.application.exception.ServiceException;
import com.w2m_api.application.services.SpaceshipService;
import com.w2m_api.application.usecase.GetSpaceshipByIdUseCase;
import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.entity.SpaceshipEntity;
import com.w2m_api.infraestructure.database.repository.SpaceshipRepository;
import com.w2m_api.model.Spaceship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@Transactional
public class SpaceshipServiceTest {

    @Autowired
    private SpaceshipService spaceshipService;

    @Autowired
    private SpaceshipRepository spaceshipRepository;

    private SpaceshipEntity spaceshipEntity;

    @BeforeEach
    public void setUp() {
        // Crea una nave en la base de datos antes de cada test
        spaceshipEntity = new SpaceshipEntity("Enterprise", "Star Trek");
        spaceshipRepository.save(spaceshipEntity);
    }

    @Test
    public void testFindById_Success() {
        Long id = spaceshipEntity.getId();

        SpaceshipDomain spaceshipDomain = spaceshipService.findById(id);

        assertNotNull(spaceshipDomain);
        assertEquals("Enterprise", spaceshipDomain.name());
        assertEquals("Star Trek", spaceshipDomain.pelicula());
    }

    @Test
    public void testFindById_NotFound() {
        Long id = 999L;
        assertThrows(SpaceshipNotFoundException.class, () -> spaceshipService.findById(id));
    }


}
