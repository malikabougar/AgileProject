package com.agile.project.dto.request;

import com.agile.project.enums.MoSCoWEnum;
import com.agile.project.enums.StatusEnum;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStoryRequestDTO {

    @NotBlank(message = "Le titre de la user story est obligatoire")
    @Size(min = 5, max = 200, message = "Le titre doit contenir entre 5 et 200 caractères")
    private String title;

    @Size(max = 2000, message = "La description ne peut pas dépasser 2000 caractères")
    private String description;

    @Size(max = 2000, message = "Les critères d'acceptation ne peuvent pas dépasser 2000 caractères")
    private String acceptanceCriteria;

    @Min(value = 0, message = "La priorité ne peut pas être négative")
    private Integer priority;

    private StatusEnum status;

    @Min(value = 1, message = "Les story points doivent être au minimum 1")
    @Max(value = 100, message = "Les story points ne peuvent pas dépasser 100")
    private Integer storyPoints;

    // ========================================
    // FACTEURS DE PRIORISATION (1-10)
    // ========================================

    @Min(value = 1, message = "La valeur métier doit être entre 1 et 10")
    @Max(value = 10, message = "La valeur métier doit être entre 1 et 10")
    private Integer businessValue;

    @Min(value = 1, message = "L'urgence doit être entre 1 et 10")
    @Max(value = 10, message = "L'urgence doit être entre 1 et 10")
    private Integer urgency;

    @Min(value = 1, message = "La complexité doit être entre 1 et 10")
    @Max(value = 10, message = "La complexité doit être entre 1 et 10")
    private Integer complexity;

    @Min(value = 1, message = "Le risque doit être entre 1 et 10")
    @Max(value = 10, message = "Le risque doit être entre 1 et 10")
    private Integer risk;

    private Boolean hasDependencies;

    // ========================================
    // TECHNIQUE DE PRIORISATION
    // ========================================

    private MoSCoWEnum moscowCategory;

    // ========================================
    // RELATIONS
    // ========================================

    @NotNull(message = "L'ID du Product Backlog est obligatoire")
    private Long productBacklogId;

    private Long epicId;
}