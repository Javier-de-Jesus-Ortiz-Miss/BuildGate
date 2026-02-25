package com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaBuildingRepository extends JpaRepository<BuildingEntity, UUID> {}