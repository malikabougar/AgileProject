package com.agile.project.service;

import com.agile.project.dto.request.UserStoryRequestDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.enums.StatusEnum;

import java.util.List;

public interface UserStoryService {


    UserStoryResponseDTO createUserStory(UserStoryRequestDTO requestDTO);

    UserStoryResponseDTO getUserStoryById(Long id);

    List<UserStoryResponseDTO> getAllUserStories();

    List<UserStoryResponseDTO> getUserStoriesByProductBacklogId(Long backlogId);

    List<UserStoryResponseDTO> getUserStoriesByEpicId(Long epicId);

    UserStoryResponseDTO updateUserStory(Long id, UserStoryRequestDTO requestDTO);

    void deleteUserStory(Long id);

    UserStoryResponseDTO updateUserStoryStatus(Long id, StatusEnum status);

    UserStoryResponseDTO updateUserStoryPriority(Long id, Integer priority);

    List<UserStoryResponseDTO> getUserStoriesSortedByPriority(Long backlogId);

    List<UserStoryResponseDTO> getUserStoriesSortedByWsjf(Long backlogId);

    void recalculateWsjfScores(Long backlogId);

    List<UserStoryResponseDTO> searchUserStoriesByTitle(String title);
}