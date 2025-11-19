package com.w2m_api.infraestructure.rest.Mapper;

import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.infraestructure.database.entity.SpaceshipEntity;
import com.w2m_api.model.Spaceship;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SpaceshipMapper {

    SpaceshipDomain toDomain(Spaceship spaceshipDto);

    Spaceship toDto(SpaceshipDomain spaceshipDomain);

    List<Spaceship> toDto(List<SpaceshipDomain> spaceshipDomains);

    // Conversión de dominio a entidad, transfiriendo el id
    default SpaceshipEntity toEntity(SpaceshipDomain domain) {
        if (domain == null) return null;
        return new SpaceshipEntity(domain.id(), domain.name(), domain.pelicula());
    }

    // Conversión de entidad a dominio
    default SpaceshipDomain toDomain(SpaceshipEntity entity) {
        if (entity == null) return null;
        return new SpaceshipDomain(entity.getId(), entity.getName(), entity.getPelicula());
    }

}
