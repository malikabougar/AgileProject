package com.agile.project.repository;

import com.agile.project.entity.Task;
import com.agile.project.enums.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour gérer les Tasks
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Trouve toutes les tasks d'une User Story
     */
    List<Task> findByUserStoryId(Long userStoryId);

    /**
     * Trouve toutes les tasks d'un Sprint Backlog
     */
    List<Task> findBySprintBacklogId(Long sprintBacklogId);

    /**
     * Trouve les tasks par statut
     */
    List<Task> findByStatus(StatusEnum status);

    /**
     * Trouve les tasks d'une User Story avec un statut spécifique
     */
    List<Task> findByUserStoryIdAndStatus(Long userStoryId, StatusEnum status);

    /**
     * Trouve les tasks d'un Sprint avec un statut spécifique
     */
    List<Task> findBySprintBacklogIdAndStatus(Long sprintBacklogId, StatusEnum status);

    /**
     * Recherche par titre (contient)
     */
    List<Task> findByTitleContainingIgnoreCase(String title);

    /**
     * Trouve les tasks en retard (heures réelles > heures estimées)
     */
    @Query("SELECT t FROM Task t WHERE t.actualHours > t.estimatedHours")
    List<Task> findOverdueTasks();

    /**
     * Compte les tasks par statut dans un sprint
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.sprintBacklog.id = :sprintId AND t.status = :status")
    Long countBySprintIdAndStatus(Long sprintId, StatusEnum status);

    /**
     * Compte les tasks par statut dans une User Story
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.userStory.id = :userStoryId AND t.status = :status")
    Long countByUserStoryIdAndStatus(Long userStoryId, StatusEnum status);

    /**
     * Calcule la somme des heures estimées d'un sprint
     */
    @Query("SELECT SUM(t.estimatedHours) FROM Task t WHERE t.sprintBacklog.id = :sprintId")
    Integer sumEstimatedHoursBySprintId(Long sprintId);

    /**
     * Calcule la somme des heures réelles d'un sprint
     */
    @Query("SELECT SUM(t.actualHours) FROM Task t WHERE t.sprintBacklog.id = :sprintId")
    Integer sumActualHoursBySprintId(Long sprintId);
}