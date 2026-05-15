package com.agile.project.service;

import com.agile.project.dto.request.TaskRequestDTO;
import com.agile.project.dto.response.TaskResponseDTO;
import com.agile.project.enums.StatusEnum;

import java.util.List;

public interface TaskService {

    TaskResponseDTO createTask(TaskRequestDTO requestDTO);

    TaskResponseDTO getTaskById(Long id);

    List<TaskResponseDTO> getAllTasks();

    List<TaskResponseDTO> getTasksByUserStoryId(Long userStoryId);

    List<TaskResponseDTO> getTasksBySprintBacklogId(Long sprintBacklogId);

    TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO);

    void deleteTask(Long id);

    TaskResponseDTO updateTaskStatus(Long id, StatusEnum status);

    TaskResponseDTO updateActualHours(Long id, Integer actualHours);

    List<TaskResponseDTO> getOverdueTasks();

    List<TaskResponseDTO> searchTasksByTitle(String title);
}