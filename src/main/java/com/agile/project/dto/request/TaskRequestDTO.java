package com.agile.project.dto.request;

import com.agile.project.enums.StatusEnum;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskRequestDTO {

    @NotBlank(message = "Le titre de la tâche est obligatoire")
    @Size(min = 3, max = 200, message = "Le titre doit contenir entre 3 et 200 caractères")
    private String title;

    @Size(max = 2000, message = "La description ne peut pas dépasser 2000 caractères")
    private String description;

    private StatusEnum status;

    @Min(value = 0, message = "L'estimation ne peut pas être négative")
    private Integer estimatedHours;

    @Min(value = 0, message = "Les heures réelles ne peuvent pas être négatives")
    private Integer actualHours;

    @NotNull(message = "L'ID de la User Story est obligatoire")
    private Long userStoryId;

    private Long sprintBacklogId;
}