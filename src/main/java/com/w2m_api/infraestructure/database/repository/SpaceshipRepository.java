package com.w2m_api.infraestructure.database.repository;

import com.w2m_api.infraestructure.database.entity.SpaceshipEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpaceshipRepository extends JpaRepository<SpaceshipEntity, Long> {
    List<SpaceshipEntity> findByNameContainingIgnoreCase(String name);
}
