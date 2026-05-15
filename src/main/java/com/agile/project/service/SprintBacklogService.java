package com.agile.project.service;

import com.agile.project.dto.request.SprintBacklogRequestDTO;
import com.agile.project.dto.response.SprintBacklogResponseDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;

import java.util.List;


public interface SprintBacklogService {

    SprintBacklogResponseDTO createSprintBacklog(SprintBacklogRequestDTO requestDTO);

    SprintBacklogResponseDTO getSprintBacklogById(Long id);

    List<SprintBacklogResponseDTO> getAllSprintBacklogs();

    List<SprintBacklogResponseDTO> getSprintBacklogsByProductBacklogId(Long productBacklogId);

    SprintBacklogResponseDTO updateSprintBacklog(Long id, SprintBacklogRequestDTO requestDTO);

    void deleteSprintBacklog(Long id);

    SprintBacklogResponseDTO addUserStoryToSprint(Long sprintId, Long userStoryId);

    SprintBacklogResponseDTO removeUserStoryFromSprint(Long sprintId, Long userStoryId);

    List<UserStoryResponseDTO> getUserStoriesBySprint(Long sprintId);

    List<SprintBacklogResponseDTO> getActiveSprints();

    List<SprintBacklogResponseDTO> getCompletedSprints();

    List<SprintBacklogResponseDTO> getUpcomingSprints();

    List<SprintBacklogResponseDTO> searchSprintsByName(String name);
}