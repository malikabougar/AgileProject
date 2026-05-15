package com.agile.project.repository;

import com.agile.project.entity.Epic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EpicRepository extends JpaRepository<Epic, Long> {

    List<Epic> findByProductBacklogId(Long productBacklogId);

    List<Epic> findByTitleContainingIgnoreCase(String title);

    Optional<Epic> findByTitle(String title);

    boolean existsByTitle(String title);

    @Query("SELECT COUNT(us) FROM UserStory us WHERE us.epic.id = :epicId")
    Long countUserStoriesByEpicId(Long epicId);
}