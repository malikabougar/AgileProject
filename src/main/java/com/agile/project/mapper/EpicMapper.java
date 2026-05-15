package com.agile.project.mapper;

import com.agile.project.dto.request.EpicRequestDTO;
import com.agile.project.dto.response.EpicResponseDTO;
import com.agile.project.entity.Epic;
import org.mapstruct.*;

import java.util.List;

/**
 * Mapper pour convertir Epic entre Entity et DTO
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EpicMapper {

    /**
     * Convertit EpicRequestDTO en Entity Epic
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "productBacklog", ignore = true) // Géré manuellement dans le service
    @Mapping(target = "userStories", ignore = true)
    Epic toEntity(EpicRequestDTO requestDTO);

    /**
     * Convertit Entity Epic en EpicResponseDTO
     */
    @Mapping(target = "productBacklogId", source = "productBacklog.id")
    @Mapping(target = "productBacklogName", source = "productBacklog.name")
    @Mapping(target = "totalUserStories", expression = "java(epic.getUserStories() != null ? epic.getUserStories().size() : 0)")
    EpicResponseDTO toResponseDTO(Epic epic);

    /**
     * Convertit une liste d'entités en liste de DTOs
     */
    List<EpicResponseDTO> toResponseDTOList(List<Epic> epics);

    /**
     * Met à jour une entité existante avec les données du DTO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "productBacklog", ignore = true) // Géré manuellement dans le service
    @Mapping(target = "userStories", ignore = true)
    void updateEntityFromDTO(EpicRequestDTO requestDTO, @MappingTarget Epic epic);
}