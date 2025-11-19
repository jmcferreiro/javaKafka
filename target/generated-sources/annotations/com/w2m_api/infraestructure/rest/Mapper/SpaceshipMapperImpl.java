package com.w2m_api.infraestructure.rest.Mapper;

import com.w2m_api.domain.model.SpaceshipDomain;
import com.w2m_api.model.Spaceship;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-19T17:37:29+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class SpaceshipMapperImpl implements SpaceshipMapper {

    @Override
    public SpaceshipDomain toDomain(Spaceship spaceshipDto) {
        if ( spaceshipDto == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String pelicula = null;

        if ( spaceshipDto.getId() != null ) {
            id = spaceshipDto.getId().longValue();
        }
        name = spaceshipDto.getName();
        pelicula = spaceshipDto.getPelicula();

        SpaceshipDomain spaceshipDomain = new SpaceshipDomain( id, name, pelicula );

        return spaceshipDomain;
    }

    @Override
    public Spaceship toDto(SpaceshipDomain spaceshipDomain) {
        if ( spaceshipDomain == null ) {
            return null;
        }

        Spaceship spaceship = new Spaceship();

        if ( spaceshipDomain.id() != null ) {
            spaceship.setId( spaceshipDomain.id().intValue() );
        }
        spaceship.setName( spaceshipDomain.name() );
        spaceship.setPelicula( spaceshipDomain.pelicula() );

        return spaceship;
    }

    @Override
    public List<Spaceship> toDto(List<SpaceshipDomain> spaceshipDomains) {
        if ( spaceshipDomains == null ) {
            return null;
        }

        List<Spaceship> list = new ArrayList<Spaceship>( spaceshipDomains.size() );
        for ( SpaceshipDomain spaceshipDomain : spaceshipDomains ) {
            list.add( toDto( spaceshipDomain ) );
        }

        return list;
    }
}
