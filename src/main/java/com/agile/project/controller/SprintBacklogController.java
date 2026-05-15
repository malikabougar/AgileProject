package com.agile.project.controller;

import com.agile.project.dto.request.SprintBacklogRequestDTO;
import com.agile.project.dto.response.ApiResponse;
import com.agile.project.dto.response.SprintBacklogResponseDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.service.SprintBacklogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprints")
@RequiredArgsConstructor
@Tag(name = "Sprint Backlog", description = "API de gestion des Sprint Backlogs")
public class SprintBacklogController {

    private final SprintBacklogService sprintBacklogService;

    @PostMapping
    @Operation(summary = "Créer un Sprint Backlog", description = "Crée un nouveau Sprint Backlog")
    public ResponseEntity<ApiResponse<SprintBacklogResponseDTO>> createSprintBacklog(
            @Valid @RequestBody SprintBacklogRequestDTO requestDTO) {

        SprintBacklogResponseDTO response = sprintBacklogService.createSprintBacklog(requestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Sprint Backlog créé avec succès", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Sprint Backlog", description = "Récupère un Sprint Backlog par son ID")
    public ResponseEntity<ApiResponse<SprintBacklogResponseDTO>> getSprintBacklogById(
            @PathVariable Long id) {

        SprintBacklogResponseDTO response = sprintBacklogService.getSprintBacklogById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Lister tous les Sprint Backlogs", description = "Récupère la liste de tous les Sprint Backlogs")
    public ResponseEntity<ApiResponse<List<SprintBacklogResponseDTO>>> getAllSprintBacklogs() {

        List<SprintBacklogResponseDTO> response = sprintBacklogService.getAllSprintBacklogs();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/backlog/{backlogId}")
    @Operation(summary = "Sprints d'un Backlog", description = "Récupère tous les Sprints d'un Product Backlog")
    public ResponseEntity<ApiResponse<List<SprintBacklogResponseDTO>>> getSprintsByProductBacklog(
            @PathVariable Long backlogId) {

        List<SprintBacklogResponseDTO> response = sprintBacklogService.getSprintBacklogsByProductBacklogId(backlogId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Sprint Backlog", description = "Met à jour un Sprint Backlog existant")
    public ResponseEntity<ApiResponse<SprintBacklogResponseDTO>> updateSprintBacklog(
            @PathVariable Long id,
            @Valid @RequestBody SprintBacklogRequestDTO requestDTO) {

        SprintBacklogResponseDTO response = sprintBacklogService.updateSprintBacklog(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Sprint Backlog mis à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Sprint Backlog", description = "Supprime un Sprint Backlog par son ID")
    public ResponseEntity<ApiResponse<Void>> deleteSprintBacklog(@PathVariable Long id) {

        sprintBacklogService.deleteSprintBacklog(id);
        return ResponseEntity.ok(ApiResponse.success("Sprint Backlog supprimé avec succès", null));
    }

    @PostMapping("/{sprintId}/user-stories/{userStoryId}")
    @Operation(summary = "Ajouter une User Story au Sprint", description = "Ajoute une User Story à un Sprint Backlog")
    public ResponseEntity<ApiResponse<SprintBacklogResponseDTO>> addUserStoryToSprint(
            @PathVariable Long sprintId,
            @PathVariable Long userStoryId) {

        SprintBacklogResponseDTO response = sprintBacklogService.addUserStoryToSprint(sprintId, userStoryId);
        return ResponseEntity.ok(ApiResponse.success("User Story ajoutée au sprint avec succès", response));
    }

    @DeleteMapping("/{sprintId}/user-stories/{userStoryId}")
    @Operation(summary = "Retirer une User Story du Sprint", description = "Retire une User Story d'un Sprint Backlog")
    public ResponseEntity<ApiResponse<SprintBacklogResponseDTO>> removeUserStoryFromSprint(
            @PathVariable Long sprintId,
            @PathVariable Long userStoryId) {

        SprintBacklogResponseDTO response = sprintBacklogService.removeUserStoryFromSprint(sprintId, userStoryId);
        return ResponseEntity.ok(ApiResponse.success("User Story retirée du sprint avec succès", response));
    }

    @GetMapping("/{sprintId}/user-stories")
    @Operation(summary = "User Stories d'un Sprint", description = "Récupère toutes les User Stories d'un Sprint")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> getUserStoriesBySprint(
            @PathVariable Long sprintId) {

        List<UserStoryResponseDTO> response = sprintBacklogService.getUserStoriesBySprint(sprintId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/active")
    @Operation(summary = "Sprints actifs", description = "Récupère tous les sprints en cours")
    public ResponseEntity<ApiResponse<List<SprintBacklogResponseDTO>>> getActiveSprints() {

        List<SprintBacklogResponseDTO> response = sprintBacklogService.getActiveSprints();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/completed")
    @Operation(summary = "Sprints terminés", description = "Récupère tous les sprints terminés")
    public ResponseEntity<ApiResponse<List<SprintBacklogResponseDTO>>> getCompletedSprints() {

        List<SprintBacklogResponseDTO> response = sprintBacklogService.getCompletedSprints();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/upcoming")
    @Operation(summary = "Sprints à venir", description = "Récupère tous les sprints à venir")
    public ResponseEntity<ApiResponse<List<SprintBacklogResponseDTO>>> getUpcomingSprints() {

        List<SprintBacklogResponseDTO> response = sprintBacklogService.getUpcomingSprints();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des Sprints", description = "Recherche des Sprints par nom")
    public ResponseEntity<ApiResponse<List<SprintBacklogResponseDTO>>> searchSprints(
            @RequestParam String name) {

        List<SprintBacklogResponseDTO> response = sprintBacklogService.searchSprintsByName(name);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}