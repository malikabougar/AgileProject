package com.agile.project.repository;

import com.agile.project.entity.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductBacklogRepository extends JpaRepository<ProductBacklog, Long> {

    List<ProductBacklog> findByNameContainingIgnoreCase(String name);

    boolean existsByName(String name);

    Optional<ProductBacklog> findByName(String name);

    List<ProductBacklog> findByCreatedDateBetween(LocalDateTime startDate, LocalDateTime endDate);


}