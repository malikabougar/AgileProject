package com.agile.project.controller;

import com.agile.project.dto.request.UserStoryRequestDTO;
import com.agile.project.dto.response.ApiResponse;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.enums.StatusEnum;
import com.agile.project.service.UserStoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-stories")
@RequiredArgsConstructor
@Tag(name = "User Story", description = "API de gestion des User Stories avec priorisation (MoSCoW, WSJF)")
public class UserStoryController {

    private final UserStoryService userStoryService;

    @PostMapping
    @Operation(summary = "Créer une User Story", description = "Crée une nouvelle User Story avec calcul automatique du score WSJF")
    public ResponseEntity<ApiResponse<UserStoryResponseDTO>> createUserStory(
            @Valid @RequestBody UserStoryRequestDTO requestDTO) {

        UserStoryResponseDTO response = userStoryService.createUserStory(requestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("User Story créée avec succès", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une User Story", description = "Récupère une User Story par son ID")
    public ResponseEntity<ApiResponse<UserStoryResponseDTO>> getUserStoryById(
            @PathVariable Long id) {

        UserStoryResponseDTO response = userStoryService.getUserStoryById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les User Stories", description = "Récupère la liste de toutes les User Stories")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> getAllUserStories() {

        List<UserStoryResponseDTO> response = userStoryService.getAllUserStories();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/backlog/{backlogId}")
    @Operation(summary = "User Stories d'un Backlog", description = "Récupère toutes les User Stories d'un Product Backlog")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> getUserStoriesByBacklog(
            @PathVariable Long backlogId) {

        List<UserStoryResponseDTO> response = userStoryService.getUserStoriesByProductBacklogId(backlogId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/epic/{epicId}")
    @Operation(summary = "User Stories d'un Epic", description = "Récupère toutes les User Stories d'un Epic")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> getUserStoriesByEpic(
            @PathVariable Long epicId) {

        List<UserStoryResponseDTO> response = userStoryService.getUserStoriesByEpicId(epicId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une User Story", description = "Met à jour une User Story (recalcul automatique du WSJF)")
    public ResponseEntity<ApiResponse<UserStoryResponseDTO>> updateUserStory(
            @PathVariable Long id,
            @Valid @RequestBody UserStoryRequestDTO requestDTO) {

        UserStoryResponseDTO response = userStoryService.updateUserStory(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("User Story mise à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une User Story", description = "Supprime une User Story par son ID")
    public ResponseEntity<ApiResponse<Void>> deleteUserStory(@PathVariable Long id) {

        userStoryService.deleteUserStory(id);
        return ResponseEntity.ok(ApiResponse.success("User Story supprimée avec succès", null));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Changer le statut", description = "Change le statut d'une User Story (TO_DO, IN_PROGRESS, DONE, BLOCKED)")
    public ResponseEntity<ApiResponse<UserStoryResponseDTO>> updateStatus(
            @PathVariable Long id,
            @RequestParam StatusEnum status) {

        UserStoryResponseDTO response = userStoryService.updateUserStoryStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Statut mis à jour avec succès", response));
    }

    @PatchMapping("/{id}/priority")
    @Operation(summary = "Changer la priorité", description = "Change la priorité manuelle d'une User Story")
    public ResponseEntity<ApiResponse<UserStoryResponseDTO>> updatePriority(
            @PathVariable Long id,
            @RequestParam Integer priority) {

        UserStoryResponseDTO response = userStoryService.updateUserStoryPriority(id, priority);
        return ResponseEntity.ok(ApiResponse.success("Priorité mise à jour avec succès", response));
    }

    @GetMapping("/backlog/{backlogId}/sorted-by-priority")
    @Operation(summary = "Trier par priorité", description = "Récupère les User Stories triées par priorité manuelle (ordre croissant)")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> getUserStoriesSortedByPriority(
            @PathVariable Long backlogId) {

        List<UserStoryResponseDTO> response = userStoryService.getUserStoriesSortedByPriority(backlogId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/backlog/{backlogId}/sorted-by-wsjf")
    @Operation(summary = "Trier par WSJF", description = "Récupère les User Stories triées par score WSJF (ordre décroissant - plus important en premier)")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> getUserStoriesSortedByWsjf(
            @PathVariable Long backlogId) {

        List<UserStoryResponseDTO> response = userStoryService.getUserStoriesSortedByWsjf(backlogId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/backlog/{backlogId}/recalculate-wsjf")
    @Operation(summary = "Recalculer WSJF", description = "Recalcule les scores WSJF de toutes les User Stories d'un backlog")
    public ResponseEntity<ApiResponse<Void>> recalculateWsjfScores(@PathVariable Long backlogId) {

        userStoryService.recalculateWsjfScores(backlogId);
        return ResponseEntity.ok(ApiResponse.success("Scores WSJF recalculés avec succès", null));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des User Stories", description = "Recherche des User Stories par titre")
    public ResponseEntity<ApiResponse<List<UserStoryResponseDTO>>> searchUserStories(
            @RequestParam String title) {

        List<UserStoryResponseDTO> response = userStoryService.searchUserStoriesByTitle(title);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}