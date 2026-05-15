package com.agile.project.controller;

import com.agile.project.dto.request.ProductBacklogRequestDTO;
import com.agile.project.dto.response.ApiResponse;
import com.agile.project.dto.response.ProductBacklogResponseDTO;
import com.agile.project.service.ProductBacklogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/backlogs")
@RequiredArgsConstructor
@Tag(name = "Product Backlog", description = "API de gestion des Product Backlogs")

public class ProductBacklogController {

    private final ProductBacklogService productBacklogService;

    @PostMapping
    @Operation(summary = "Créer un Product Backlog", description = "Crée un nouveau Product Backlog")
    public ResponseEntity<ApiResponse<ProductBacklogResponseDTO>> createProductBacklog(

            @Valid @RequestBody ProductBacklogRequestDTO requestDTO) {

        ProductBacklogResponseDTO response = productBacklogService.createProductBacklog(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product Backlog créé avec succès", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Product Backlog", description = "Récupère un Product Backlog par son ID")
    public ResponseEntity<ApiResponse<ProductBacklogResponseDTO>> getProductBacklogById(
            @PathVariable Long id) {

        ProductBacklogResponseDTO response = productBacklogService.getProductBacklogById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Lister tous les Product Backlogs", description = "Récupère la liste de tous les Product Backlogs")
    public ResponseEntity<ApiResponse<List<ProductBacklogResponseDTO>>> getAllProductBacklogs() {

        List<ProductBacklogResponseDTO> response = productBacklogService.getAllProductBacklogs();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Product Backlog", description = "Met à jour un Product Backlog existant")
    public ResponseEntity<ApiResponse<ProductBacklogResponseDTO>> updateProductBacklog(
            @PathVariable Long id,
            @Valid @RequestBody ProductBacklogRequestDTO requestDTO) {

        ProductBacklogResponseDTO response = productBacklogService.updateProductBacklog(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Product Backlog mis à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Product Backlog", description = "Supprime un Product Backlog par son ID")
    public ResponseEntity<ApiResponse<Void>> deleteProductBacklog(@PathVariable Long id) {

        productBacklogService.deleteProductBacklog(id);
        return ResponseEntity.ok(ApiResponse.success("Product Backlog supprimé avec succès", null));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des Product Backlogs", description = "Recherche des Product Backlogs par nom")
    public ResponseEntity<ApiResponse<List<ProductBacklogResponseDTO>>> searchProductBacklogs(
            @RequestParam String name) {

        List<ProductBacklogResponseDTO> response = productBacklogService.searchProductBacklogsByName(name);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}



