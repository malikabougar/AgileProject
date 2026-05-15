package com.agile.project.controller;

import com.agile.project.dto.request.EpicRequestDTO;
import com.agile.project.dto.response.ApiResponse;
import com.agile.project.dto.response.EpicResponseDTO;
import com.agile.project.service.EpicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/epics")
@RequiredArgsConstructor
@Tag(name = "Epic", description = "API de gestion des Epics")
public class EpicController {

    private final EpicService epicService;

    @PostMapping
    @Operation(summary = "Créer un Epic", description = "Crée un nouvel Epic")
    public ResponseEntity<ApiResponse<EpicResponseDTO>> createEpic(
            @Valid @RequestBody EpicRequestDTO requestDTO) {

        EpicResponseDTO response = epicService.createEpic(requestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Epic créé avec succès", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Epic", description = "Récupère un Epic par son ID")
    public ResponseEntity<ApiResponse<EpicResponseDTO>> getEpicById(@PathVariable Long id) {

        EpicResponseDTO response = epicService.getEpicById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Lister tous les Epics", description = "Récupère la liste de tous les Epics")
    public ResponseEntity<ApiResponse<List<EpicResponseDTO>>> getAllEpics() {

        List<EpicResponseDTO> response = epicService.getAllEpics();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/backlog/{backlogId}")
    @Operation(summary = "Lister les Epics d'un Backlog", description = "Récupère tous les Epics d'un Product Backlog")
    public ResponseEntity<ApiResponse<List<EpicResponseDTO>>> getEpicsByProductBacklog(
            @PathVariable Long backlogId) {

        List<EpicResponseDTO> response = epicService.getEpicsByProductBacklogId(backlogId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Epic", description = "Met à jour un Epic existant")
    public ResponseEntity<ApiResponse<EpicResponseDTO>> updateEpic(
            @PathVariable Long id,
            @Valid @RequestBody EpicRequestDTO requestDTO) {

        EpicResponseDTO response = epicService.updateEpic(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Epic mis à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Epic", description = "Supprime un Epic par son ID")
    public ResponseEntity<ApiResponse<Void>> deleteEpic(@PathVariable Long id) {

        epicService.deleteEpic(id);
        return ResponseEntity.ok(ApiResponse.success("Epic supprimé avec succès", null));
    }

    @GetMapping("/{id}/user-stories")
    @Operation(summary = "User Stories d'un Epic", description = "Récupère toutes les User Stories liées à un Epic")
    public ResponseEntity<ApiResponse<List<com.agile.project.dto.response.UserStoryResponseDTO>>> getUserStoriesByEpic(
            @PathVariable Long id) {

        List<com.agile.project.dto.response.UserStoryResponseDTO> response = epicService.getUserStoriesByEpicId(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des Epics", description = "Recherche des Epics par titre")
    public ResponseEntity<ApiResponse<List<EpicResponseDTO>>> searchEpics(
            @RequestParam String title) {

        List<EpicResponseDTO> response = epicService.searchEpicsByTitle(title);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}