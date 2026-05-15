package com.agile.project.controller;

import com.agile.project.dto.request.TaskRequestDTO;
import com.agile.project.dto.response.ApiResponse;
import com.agile.project.dto.response.TaskResponseDTO;
import com.agile.project.enums.StatusEnum;
import com.agile.project.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Task", description = "API de gestion des Tasks (tâches)")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Créer une Task", description = "Crée une nouvelle Task pour une User Story")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> createTask(
            @Valid @RequestBody TaskRequestDTO requestDTO) {

        TaskResponseDTO response = taskService.createTask(requestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Task créée avec succès", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une Task", description = "Récupère une Task par son ID")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> getTaskById(@PathVariable Long id) {

        TaskResponseDTO response = taskService.getTaskById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les Tasks", description = "Récupère la liste de toutes les Tasks")
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> getAllTasks() {

        List<TaskResponseDTO> response = taskService.getAllTasks();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/user-story/{userStoryId}")
    @Operation(summary = "Tasks d'une User Story", description = "Récupère toutes les Tasks d'une User Story")
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> getTasksByUserStory(
            @PathVariable Long userStoryId) {

        List<TaskResponseDTO> response = taskService.getTasksByUserStoryId(userStoryId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/sprint/{sprintId}")
    @Operation(summary = "Tasks d'un Sprint", description = "Récupère toutes les Tasks d'un Sprint Backlog")
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> getTasksBySprint(
            @PathVariable Long sprintId) {

        List<TaskResponseDTO> response = taskService.getTasksBySprintBacklogId(sprintId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une Task", description = "Met à jour une Task existante")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO requestDTO) {

        TaskResponseDTO response = taskService.updateTask(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Task mise à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une Task", description = "Supprime une Task par son ID")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);
        return ResponseEntity.ok(ApiResponse.success("Task supprimée avec succès", null));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Changer le statut", description = "Change le statut d'une Task (TO_DO, IN_PROGRESS, DONE, BLOCKED)")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam StatusEnum status) {

        TaskResponseDTO response = taskService.updateTaskStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Statut mis à jour avec succès", response));
    }

    @PatchMapping("/{id}/actual-hours")
    @Operation(summary = "Mettre à jour les heures réelles", description = "Met à jour les heures réellement passées sur une Task")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> updateActualHours(
            @PathVariable Long id,
            @RequestParam Integer actualHours) {

        TaskResponseDTO response = taskService.updateActualHours(id, actualHours);
        return ResponseEntity.ok(ApiResponse.success("Heures réelles mises à jour avec succès", response));
    }

    @GetMapping("/overdue")
    @Operation(summary = "Tasks en retard", description = "Récupère toutes les Tasks en retard (heures réelles > heures estimées)")
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> getOverdueTasks() {

        List<TaskResponseDTO> response = taskService.getOverdueTasks();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des Tasks", description = "Recherche des Tasks par titre")
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> searchTasks(
            @RequestParam String title) {

        List<TaskResponseDTO> response = taskService.searchTasksByTitle(title);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}