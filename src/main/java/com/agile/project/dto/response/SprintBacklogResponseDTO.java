package com.agile.project.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SprintBacklogResponseDTO {

    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String goal;
    private Integer sprintDuration; // Durée en jours
    private Boolean isActive; // Sprint en cours
    private Boolean isCompleted; // Sprint terminé

    private Long productBacklogId;
    private String productBacklogName;

    private Integer totalUserStories;
    private Integer totalTasks;
    private Integer completedUserStories;
    private Integer completedTasks;

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}