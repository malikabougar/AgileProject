package com.agile.project.repository;

import com.agile.project.entity.UserStory;
import com.agile.project.enums.MoSCoWEnum;
import com.agile.project.enums.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour gérer les User Stories
 */
@Repository
public interface UserStoryRepository extends JpaRepository<UserStory, Long> {

    /**
     * Trouve toutes les User Stories d'un Product Backlog
     */
    List<UserStory> findByProductBacklogId(Long productBacklogId);

    /**
     * Trouve toutes les User Stories d'un Epic
     */
    List<UserStory> findByEpicId(Long epicId);

    /**
     * Trouve les User Stories par statut
     */
    List<UserStory> findByStatus(StatusEnum status);

    /**
     * Trouve les User Stories par catégorie MoSCoW
     */
    List<UserStory> findByMoscowCategory(MoSCoWEnum category);

    /**
     * Trouve les User Stories d'un backlog triées par priorité (ASC)
     */
    List<UserStory> findByProductBacklogIdOrderByPriorityAsc(Long backlogId);

    /**
     * Trouve les User Stories d'un backlog triées par score WSJF (DESC)
     */
    List<UserStory> findByProductBacklogIdOrderByWsjfScoreDesc(Long backlogId);

    /**
     * Recherche par titre (contient)
     */
    List<UserStory> findByTitleContainingIgnoreCase(String title);

    /**
     * Trouve les User Stories avec dépendances
     */
    List<UserStory> findByHasDependenciesTrue();

    /**
     * Trouve les User Stories d'un backlog avec un statut spécifique
     */
    List<UserStory> findByProductBacklogIdAndStatus(Long backlogId, StatusEnum status);

    /**
     * Trouve les User Stories non assignées à un Epic
     */
    @Query("SELECT us FROM UserStory us WHERE us.epic IS NULL AND us.productBacklog.id = :backlogId")
    List<UserStory> findUnassignedUserStoriesByBacklogId(Long backlogId);

    /**
     * Compte les User Stories par statut dans un backlog
     */
    @Query("SELECT COUNT(us) FROM UserStory us WHERE us.productBacklog.id = :backlogId AND us.status = :status")
    Long countByBacklogIdAndStatus(Long backlogId, StatusEnum status);

    /**
     * Calcule la somme des Story Points d'un backlog
     */
    @Query("SELECT SUM(us.storyPoints) FROM UserStory us WHERE us.productBacklog.id = :backlogId")
    Integer sumStoryPointsByBacklogId(Long backlogId);
}