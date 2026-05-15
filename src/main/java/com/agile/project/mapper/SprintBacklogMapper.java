package com.agile.project.mapper;

import com.agile.project.dto.request.SprintBacklogRequestDTO;
import com.agile.project.dto.response.SprintBacklogResponseDTO;
import com.agile.project.entity.SprintBacklog;
import com.agile.project.enums.StatusEnum;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface SprintBacklogMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    SprintBacklog toEntity(SprintBacklogRequestDTO requestDTO);


    @Mapping(target = "productBacklogId", source = "productBacklog.id")
    @Mapping(target = "productBacklogName", source = "productBacklog.name")
    @Mapping(target = "sprintDuration", expression = "java(sprintBacklog.getSprintDuration())")
    @Mapping(target = "isActive", expression = "java(sprintBacklog.isActive())")
    @Mapping(target = "isCompleted", expression = "java(sprintBacklog.isCompleted())")
    @Mapping(target = "totalUserStories", expression = "java(sprintBacklog.getUserStories() != null ? sprintBacklog.getUserStories().size() : 0)")
    @Mapping(target = "totalTasks", expression = "java(sprintBacklog.getTasks() != null ? sprintBacklog.getTasks().size() : 0)")
    @Mapping(target = "completedUserStories", expression = "java(countCompletedUserStories(sprintBacklog))")
    @Mapping(target = "completedTasks", expression = "java(countCompletedTasks(sprintBacklog))")
    SprintBacklogResponseDTO toResponseDTO(SprintBacklog sprintBacklog);

    List<SprintBacklogResponseDTO> toResponseDTOList(List<SprintBacklog> sprintBacklogs);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    void updateEntityFromDTO(SprintBacklogRequestDTO requestDTO, @MappingTarget SprintBacklog sprintBacklog);


    default int countCompletedUserStories(SprintBacklog sprintBacklog) {
        if (sprintBacklog.getUserStories() == null) return 0;
        return (int) sprintBacklog.getUserStories().stream()
                .filter(us -> us.getStatus() == StatusEnum.DONE)
                .count();
    }


    default int countCompletedTasks(SprintBacklog sprintBacklog) {
        if (sprintBacklog.getTasks() == null) return 0;
        return (int) sprintBacklog.getTasks().stream()
                .filter(t -> t.getStatus() == StatusEnum.DONE)
                .count();
    }
}