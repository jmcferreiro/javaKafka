package com.w2m_api;

import com.w2m_api.api.SpaceshipsApi;
import com.w2m_api.application.ports.SpaceshipRepositoryPort;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.rest.SpaceShipController;
import com.w2m_api.infraestructure.rest.Mapper.SpaceshipMapper;
import com.w2m_api.model.Spaceship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class W2mApiApplicationTests {

    @Mock
    private SpaceshipRepositoryPort spaceshipRepositoryPort;

    @Mock
    private SpaceshipMapper spaceshipMapper;

    @InjectMocks
    private SpaceShipController spaceShipController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSpaceshipsIdGet() {
        // Arrange
        long id = 1L;
        SpaceshipDomain spaceshipDomain = new SpaceshipDomain(1L, "Pueba", "Prueba");

        Spaceship spaceshipDto = new Spaceship();
        spaceshipDto.setId((int)id);
        spaceshipDto.setName("Enterprise");

        when(spaceshipRepositoryPort.findById(id)).thenReturn(spaceshipDomain);
        when(spaceshipMapper.toDto(spaceshipDomain)).thenReturn(spaceshipDto);

        // Act
        ResponseEntity<Spaceship> response = spaceShipController.spaceshipsIdGet((int)id);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(spaceshipDto, response.getBody());
    }

    @Test
    void testSpaceshipsGet() {
        // Arrange
        int page = 0;
        int size = 10;
        SpaceshipDomain spaceshipDomain = new SpaceshipDomain(1L, "Pueba", "Prueba");

        Spaceship spaceshipDto = new Spaceship();
        spaceshipDto.setId(1);
        spaceshipDto.setName("Enterprise");

        when(spaceshipRepositoryPort.findAll(page, size)).thenReturn(Collections.singletonList(spaceshipDomain));
        when(spaceshipMapper.toDto(spaceshipDomain)).thenReturn(spaceshipDto);

        // Act
        ResponseEntity<List<Spaceship>> response = spaceShipController.spaceshipsGet(page, size);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals(spaceshipDto, response.getBody().get(0));
    }

    @Test
    void testSpaceshipsPost() {
        // Arrange
        Spaceship spaceshipDto = new Spaceship();
        spaceshipDto.setId(1);
        spaceshipDto.setName("Enterprise");

        SpaceshipDomain spaceshipDomain = new SpaceshipDomain(1L, "Pueba", "Prueba");

        when(spaceshipMapper.toDomain(spaceshipDto)).thenReturn(spaceshipDomain);
        when(spaceshipRepositoryPort.createSpaceship(spaceshipDomain)).thenReturn(spaceshipDomain);
        when(spaceshipMapper.toDto(spaceshipDomain)).thenReturn(spaceshipDto);

        // Act
        ResponseEntity<Spaceship> response = spaceShipController.spaceshipsPost(spaceshipDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(spaceshipDto, response.getBody());
    }

    @Test
    void testSpaceshipsIdDelete() {
        // Arrange
        Integer id = 1;
        doNothing().when(spaceshipRepositoryPort).deleteById(id.longValue());

        // Act
        ResponseEntity<Void> response = spaceShipController.spaceshipsIdDelete(id);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }
}