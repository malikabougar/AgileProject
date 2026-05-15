package com.agile.project.dto.response;

import com.agile.project.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private StatusEnum status;
    private Integer estimatedHours;
    private Integer actualHours;
    private Integer progressPercentage;
    private Boolean isOverdue;

    // Relations
    private Long userStoryId;
    private String userStoryTitle;
    private Long sprintBacklogId;
    private String sprintBacklogName;

    // Métadonnées
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}