package com.agile.project.dto.response;

import com.agile.project.enums.MoSCoWEnum;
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
public class UserStoryResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String acceptanceCriteria;
    private Integer priority;
    private StatusEnum status;
    private Integer storyPoints;

    private Integer businessValue;
    private Integer urgency;
    private Integer complexity;
    private Integer risk;
    private Boolean hasDependencies;

    private MoSCoWEnum moscowCategory;
    private Double wsjfScore;

    private Long epicId;
    private String epicTitle;
    private Long productBacklogId;
    private String productBacklogName;


    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}