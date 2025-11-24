package org.example.repository;

import org.example.domain.entity.Container;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContainerRepository extends JpaRepository<Container, Long> {
    Optional<Container> findByContainerCode(String containerCode);
    
    List<Container> findByContainerType(String containerType);
    
    @Query("SELECT c FROM Container c WHERE c.currentLevel / c.capacity >= 0.9")
    List<Container> findFullContainers();
    
    List<Container> findByLocationId(Long locationId);
}

