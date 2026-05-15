package com.agile.project.mapper;

import com.agile.project.dto.request.TaskRequestDTO;
import com.agile.project.dto.response.TaskResponseDTO;
import com.agile.project.entity.Task;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface TaskMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "userStory", ignore = true)
    @Mapping(target = "sprintBacklog", ignore = true)
    Task toEntity(TaskRequestDTO requestDTO);

    @Mapping(target = "userStoryId", source = "userStory.id")
    @Mapping(target = "userStoryTitle", source = "userStory.title")
    @Mapping(target = "sprintBacklogId", source = "sprintBacklog.id")
    @Mapping(target = "sprintBacklogName", source = "sprintBacklog.name")
    @Mapping(target = "progressPercentage", expression = "java(task.getProgressPercentage())")
    @Mapping(target = "isOverdue", expression = "java(task.isOverdue())")
    TaskResponseDTO toResponseDTO(Task task);

    List<TaskResponseDTO> toResponseDTOList(List<Task> tasks);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "userStory", ignore = true)
    @Mapping(target = "sprintBacklog", ignore = true)
    void updateEntityFromDTO(TaskRequestDTO requestDTO, @MappingTarget Task task);
}