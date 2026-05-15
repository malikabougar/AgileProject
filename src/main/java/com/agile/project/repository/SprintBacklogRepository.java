package com.agile.project.repository;

import com.agile.project.entity.SprintBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SprintBacklogRepository extends JpaRepository<SprintBacklog, Long> {

    List<SprintBacklog> findByProductBacklogId(Long productBacklogId);

    List<SprintBacklog> findByNameContainingIgnoreCase(String name);

    Optional<SprintBacklog> findByName(String name);


    boolean existsByName(String name);

    @Query("SELECT s FROM SprintBacklog s WHERE s.startDate <= :today AND s.endDate >= :today")
    List<SprintBacklog> findActiveSprints(LocalDate today);

    @Query("SELECT s FROM SprintBacklog s WHERE s.endDate < :today")
    List<SprintBacklog> findCompletedSprints(LocalDate today);


    @Query("SELECT s FROM SprintBacklog s WHERE s.startDate > :today")
    List<SprintBacklog> findUpcomingSprints(LocalDate today);

    List<SprintBacklog> findByStartDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("SELECT COUNT(us) FROM UserStory us WHERE us.sprintBacklog.id = :sprintId")
    Long countUserStoriesBySprintId(Long sprintId);


    @Query("SELECT COUNT(t) FROM Task t WHERE t.sprintBacklog.id = :sprintId")
    Long countTasksBySprintId(Long sprintId);
}