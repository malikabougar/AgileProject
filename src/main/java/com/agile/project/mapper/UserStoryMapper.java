package com.agile.project.mapper;

import com.agile.project.dto.request.UserStoryRequestDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.entity.UserStory;
import org.mapstruct.*;

import java.util.List;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserStoryMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "wsjfScore", ignore = true) // Calculé automatiquement par @PrePersist
    @Mapping(target = "productBacklog", ignore = true) // Géré manuellement dans le service
    @Mapping(target = "epic", ignore = true) // Géré manuellement dans le service
    UserStory toEntity(UserStoryRequestDTO requestDTO);

    /**
     * Convertit Entity UserStory en UserStoryResponseDTO
     */
    @Mapping(target = "epicId", source = "epic.id")
    @Mapping(target = "epicTitle", source = "epic.title")
    @Mapping(target = "productBacklogId", source = "productBacklog.id")
    @Mapping(target = "productBacklogName", source = "productBacklog.name")
    UserStoryResponseDTO toResponseDTO(UserStory userStory);


    List<UserStoryResponseDTO> toResponseDTOList(List<UserStory> userStories);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "wsjfScore", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "epic", ignore = true)
    void updateEntityFromDTO(UserStoryRequestDTO requestDTO, @MappingTarget UserStory userStory);
}