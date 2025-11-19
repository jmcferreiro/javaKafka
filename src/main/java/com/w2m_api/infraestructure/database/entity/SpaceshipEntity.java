package com.w2m_api.infraestructure.database.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "\"spaceships\"")
public class SpaceshipEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String pelicula;

    protected SpaceshipEntity() {}

    public SpaceshipEntity(String name, String model) {
        this.name = name;
        this.pelicula = model;
    }

    public SpaceshipEntity(Long id, String name, String pelicula) {
        this.id = id;
        this.name = name;
        this.pelicula = pelicula;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPelicula() {
        return pelicula;
    }
}
