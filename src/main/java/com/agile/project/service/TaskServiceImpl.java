package com.agile.project.service;

import com.agile.project.dto.request.TaskRequestDTO;
import com.agile.project.dto.response.TaskResponseDTO;
import com.agile.project.entity.SprintBacklog;
import com.agile.project.entity.Task;
import com.agile.project.entity.UserStory;
import com.agile.project.enums.StatusEnum;
import com.agile.project.exception.ResourceNotFoundException;
import com.agile.project.mapper.TaskMapper;
import com.agile.project.repository.SprintBacklogRepository;
import com.agile.project.repository.TaskRepository;
import com.agile.project.repository.UserStoryRepository;
import com.agile.project.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final SprintBacklogRepository sprintBacklogRepository;
    private final TaskMapper taskMapper;

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        log.info("Création d'une nouvelle Task: {}", requestDTO.getTitle());

        UserStory userStory = userStoryRepository.findById(requestDTO.getUserStoryId())
                .orElseThrow(() -> new ResourceNotFoundException("User Story", requestDTO.getUserStoryId()));

        SprintBacklog sprintBacklog = null;
        if (requestDTO.getSprintBacklogId() != null) {
            sprintBacklog = sprintBacklogRepository.findById(requestDTO.getSprintBacklogId())
                    .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", requestDTO.getSprintBacklogId()));
        } else if (userStory.getSprintBacklog() != null) {
            // Si la User Story est dans un sprint, la task y est automatiquement associée
            sprintBacklog = userStory.getSprintBacklog();
        }

        Task task = taskMapper.toEntity(requestDTO);
        task.setUserStory(userStory);
        task.setSprintBacklog(sprintBacklog);

        Task savedTask = taskRepository.save(task);
        log.info("Task créée avec succès: ID = {}", savedTask.getId());

        return taskMapper.toResponseDTO(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Long id) {
        log.info("Récupération de la Task avec ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        return taskMapper.toResponseDTO(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks() {
        log.info("Récupération de toutes les Tasks");

        List<Task> tasks = taskRepository.findAll();
        return taskMapper.toResponseDTOList(tasks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByUserStoryId(Long userStoryId) {
        log.info("Récupération des Tasks de la User Story ID: {}", userStoryId);

        if (!userStoryRepository.existsById(userStoryId)) {
            throw new ResourceNotFoundException("User Story", userStoryId);
        }

        List<Task> tasks = taskRepository.findByUserStoryId(userStoryId);
        return taskMapper.toResponseDTOList(tasks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksBySprintBacklogId(Long sprintBacklogId) {
        log.info("Récupération des Tasks du Sprint Backlog ID: {}", sprintBacklogId);

        if (!sprintBacklogRepository.existsById(sprintBacklogId)) {
            throw new ResourceNotFoundException("Sprint Backlog", sprintBacklogId);
        }

        List<Task> tasks = taskRepository.findBySprintBacklogId(sprintBacklogId);
        return taskMapper.toResponseDTOList(tasks);
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO) {
        log.info("Mise à jour de la Task ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        UserStory userStory = userStoryRepository.findById(requestDTO.getUserStoryId())
                .orElseThrow(() -> new ResourceNotFoundException("User Story", requestDTO.getUserStoryId()));

        SprintBacklog sprintBacklog = null;
        if (requestDTO.getSprintBacklogId() != null) {
            sprintBacklog = sprintBacklogRepository.findById(requestDTO.getSprintBacklogId())
                    .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", requestDTO.getSprintBacklogId()));
        }

        taskMapper.updateEntityFromDTO(requestDTO, task);
        task.setUserStory(userStory);
        task.setSprintBacklog(sprintBacklog);

        Task updatedTask = taskRepository.save(task);
        log.info("Task mise à jour avec succès: ID = {}", id);

        return taskMapper.toResponseDTO(updatedTask);
    }

    @Override
    public void deleteTask(Long id) {
        log.info("Suppression de la Task ID: {}", id);

        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task", id);
        }

        taskRepository.deleteById(id);
        log.info("Task supprimée avec succès: ID = {}", id);
    }

    @Override
    public TaskResponseDTO updateTaskStatus(Long id, StatusEnum status) {
        log.info("Mise à jour du statut de la Task ID: {} vers {}", id, status);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        task.setStatus(status);
        Task updatedTask = taskRepository.save(task);

        return taskMapper.toResponseDTO(updatedTask);
    }

    @Override
    public TaskResponseDTO updateActualHours(Long id, Integer actualHours) {
        log.info("Mise à jour des heures réelles de la Task ID: {} à {}", id, actualHours);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        task.setActualHours(actualHours);
        Task updatedTask = taskRepository.save(task);

        return taskMapper.toResponseDTO(updatedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getOverdueTasks() {
        log.info("Récupération des Tasks en retard");

        List<Task> tasks = taskRepository.findOverdueTasks();
        return taskMapper.toResponseDTOList(tasks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> searchTasksByTitle(String title) {
        log.info("Recherche de Tasks par titre: {}", title);

        List<Task> tasks = taskRepository.findByTitleContainingIgnoreCase(title);
        return taskMapper.toResponseDTOList(tasks);
    }
}