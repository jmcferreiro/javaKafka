package com.w2m_api.infraestructure.rest;

import com.w2m_api.api.SpaceshipsApi;
import com.w2m_api.application.ports.SpaceshipRepositoryPort;
import com.w2m_api.domain.exception.SpaceshipNotFoundException;
import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.rest.Mapper.SpaceshipMapper;
import com.w2m_api.model.Spaceship;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SpaceShipController implements SpaceshipsApi {

    private final SpaceshipRepositoryPort spaceshipRepositoryPort;
    private final SpaceshipMapper spaceshipMapper;

    @Autowired
    public SpaceShipController(SpaceshipRepositoryPort spaceshipRepositoryPort, SpaceshipMapper spaceshipMapper) {
        this.spaceshipRepositoryPort = spaceshipRepositoryPort;
        this.spaceshipMapper = spaceshipMapper;
    }

    @Override
    public ResponseEntity<Spaceship> spaceshipsIdGet(@PathVariable("id") Integer id) {
        try {
            SpaceshipDomain spaceshipDomain = spaceshipRepositoryPort.findById((long) id);
            Spaceship spaceshipDto = spaceshipMapper.toDto(spaceshipDomain);
            return ResponseEntity.ok(spaceshipDto);
        } catch (SpaceshipNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }


    @Override
    public ResponseEntity<List<Spaceship>> spaceshipsGet(
            @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
            @RequestParam(value = "size", required = false, defaultValue = "10") Integer size
    ) {
        List<SpaceshipDomain> spaceshipDomains = spaceshipRepositoryPort.findAll(page, size);

        List<Spaceship> responseDtos = spaceshipDomains.stream()
                .map(spaceshipMapper::toDto)
                .toList();

        return ResponseEntity.ok(responseDtos);
    }

    @Override
    public ResponseEntity<Void> spaceshipsIdPut(Integer id, @Valid Spaceship spaceship) {
        System.out.println("ID recibido en el controlador: " + id);
        System.out.println("ID en el objeto Spaceship recibido: " + spaceship.getId());
        try {
            spaceshipRepositoryPort.updateSpaceship(id.longValue(), spaceshipMapper.toDomain(spaceship));
            return ResponseEntity.noContent().build();
        } catch (SpaceshipNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<Spaceship> spaceshipsPost(@Parameter(name = "Spaceship", description = "") @Valid @RequestBody(required = false) Spaceship spaceship){
        SpaceshipDomain spaceshipDomain = spaceshipMapper.toDomain(spaceship);
        SpaceshipDomain createdSpaceship = spaceshipRepositoryPort.createSpaceship(spaceshipDomain);
        Spaceship responseDto = spaceshipMapper.toDto(createdSpaceship);
        return ResponseEntity.ok(responseDto) ;
    }

    @Override
    public ResponseEntity<List<Spaceship>> spaceshipsSearchGet(@RequestParam("query") String query) {
        List<SpaceshipDomain> spaceships = spaceshipRepositoryPort.findByNameContaining(query);
        List<Spaceship> responseDto = spaceshipMapper.toDto(spaceships);
        return ResponseEntity.ok(responseDto);
    }

    @Override
    public ResponseEntity<Void> spaceshipsIdDelete(@PathVariable("id") Integer id) {
        try {
            spaceshipRepositoryPort.deleteById((long)id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
