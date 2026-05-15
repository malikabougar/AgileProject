package com.agile.project.service;

import com.agile.project.dto.request.UserStoryRequestDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.entity.Epic;
import com.agile.project.entity.ProductBacklog;
import com.agile.project.entity.UserStory;
import com.agile.project.enums.StatusEnum;
import com.agile.project.exception.ResourceNotFoundException;
import com.agile.project.mapper.UserStoryMapper;
import com.agile.project.repository.EpicRepository;
import com.agile.project.repository.ProductBacklogRepository;
import com.agile.project.repository.UserStoryRepository;
import com.agile.project.service.UserStoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserStoryServiceImpl implements UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicRepository epicRepository;
    private final UserStoryMapper userStoryMapper;

    @Override
    public UserStoryResponseDTO createUserStory(UserStoryRequestDTO requestDTO) {
        log.info("Création d'une nouvelle User Story: {}", requestDTO.getTitle());

        ProductBacklog productBacklog = productBacklogRepository.findById(requestDTO.getProductBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", requestDTO.getProductBacklogId()));

        Epic epic = null;
        if (requestDTO.getEpicId() != null) {
            epic = epicRepository.findById(requestDTO.getEpicId())
                    .orElseThrow(() -> new ResourceNotFoundException("Epic", requestDTO.getEpicId()));
        }

        // Mapping avec MapStruct
        UserStory userStory = userStoryMapper.toEntity(requestDTO);
        userStory.setProductBacklog(productBacklog);
        userStory.setEpic(epic);

        // Le score WSJF sera calculé automatiquement par @PrePersist
        UserStory savedUserStory = userStoryRepository.save(userStory);
        log.info("User Story créée avec succès: ID = {}, WSJF Score = {}",
                savedUserStory.getId(), savedUserStory.getWsjfScore());

        return userStoryMapper.toResponseDTO(savedUserStory);
    }

    @Override
    @Transactional(readOnly = true)
    public UserStoryResponseDTO getUserStoryById(Long id) {
        log.info("Récupération de la User Story avec ID: {}", id);

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Story", id));

        return userStoryMapper.toResponseDTO(userStory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getAllUserStories() {
        log.info("Récupération de toutes les User Stories");

        List<UserStory> userStories = userStoryRepository.findAll();
        return userStoryMapper.toResponseDTOList(userStories);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getUserStoriesByProductBacklogId(Long backlogId) {
        log.info("Récupération des User Stories du Product Backlog ID: {}", backlogId);

        if (!productBacklogRepository.existsById(backlogId)) {
            throw new ResourceNotFoundException("Product Backlog", backlogId);
        }

        List<UserStory> userStories = userStoryRepository.findByProductBacklogId(backlogId);
        return userStoryMapper.toResponseDTOList(userStories);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getUserStoriesByEpicId(Long epicId) {
        log.info("Récupération des User Stories de l'Epic ID: {}", epicId);

        if (!epicRepository.existsById(epicId)) {
            throw new ResourceNotFoundException("Epic", epicId);
        }

        List<UserStory> userStories = userStoryRepository.findByEpicId(epicId);
        return userStoryMapper.toResponseDTOList(userStories);
    }

    @Override
    public UserStoryResponseDTO updateUserStory(Long id, UserStoryRequestDTO requestDTO) {
        log.info("Mise à jour de la User Story ID: {}", id);

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Story", id));

        ProductBacklog productBacklog = productBacklogRepository.findById(requestDTO.getProductBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", requestDTO.getProductBacklogId()));

        Epic epic = null;
        if (requestDTO.getEpicId() != null) {
            epic = epicRepository.findById(requestDTO.getEpicId())
                    .orElseThrow(() -> new ResourceNotFoundException("Epic", requestDTO.getEpicId()));
        }

        // Mise à jour avec MapStruct
        userStoryMapper.updateEntityFromDTO(requestDTO, userStory);
        userStory.setProductBacklog(productBacklog);
        userStory.setEpic(epic);

        // Le score WSJF sera recalculé automatiquement par @PreUpdate
        UserStory updatedUserStory = userStoryRepository.save(userStory);
        log.info("User Story mise à jour avec succès: ID = {}, Nouveau WSJF Score = {}",
                id, updatedUserStory.getWsjfScore());

        return userStoryMapper.toResponseDTO(updatedUserStory);
    }

    @Override
    public void deleteUserStory(Long id) {
        log.info("Suppression de la User Story ID: {}", id);

        if (!userStoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("User Story", id);
        }

        userStoryRepository.deleteById(id);
        log.info("User Story supprimée avec succès: ID = {}", id);
    }

    @Override
    public UserStoryResponseDTO updateUserStoryStatus(Long id, StatusEnum status) {
        log.info("Mise à jour du statut de la User Story ID: {} vers {}", id, status);

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Story", id));

        userStory.setStatus(status);
        UserStory updatedUserStory = userStoryRepository.save(userStory);

        return userStoryMapper.toResponseDTO(updatedUserStory);
    }

    @Override
    public UserStoryResponseDTO updateUserStoryPriority(Long id, Integer priority) {
        log.info("Mise à jour de la priorité de la User Story ID: {} vers {}", id, priority);

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Story", id));

        userStory.setPriority(priority);
        UserStory updatedUserStory = userStoryRepository.save(userStory);

        return userStoryMapper.toResponseDTO(updatedUserStory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getUserStoriesSortedByPriority(Long backlogId) {
        log.info("Récupération des User Stories triées par priorité du Backlog ID: {}", backlogId);

        if (!productBacklogRepository.existsById(backlogId)) {
            throw new ResourceNotFoundException("Product Backlog", backlogId);
        }

        List<UserStory> userStories = userStoryRepository.findByProductBacklogIdOrderByPriorityAsc(backlogId);
        return userStoryMapper.toResponseDTOList(userStories);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getUserStoriesSortedByWsjf(Long backlogId) {
        log.info("Récupération des User Stories triées par WSJF du Backlog ID: {}", backlogId);

        if (!productBacklogRepository.existsById(backlogId)) {
            throw new ResourceNotFoundException("Product Backlog", backlogId);
        }

        List<UserStory> userStories = userStoryRepository.findByProductBacklogIdOrderByWsjfScoreDesc(backlogId);
        return userStoryMapper.toResponseDTOList(userStories);
    }

    @Override
    public void recalculateWsjfScores(Long backlogId) {
        log.info("Recalcul des scores WSJF pour le Backlog ID: {}", backlogId);

        if (!productBacklogRepository.existsById(backlogId)) {
            throw new ResourceNotFoundException("Product Backlog", backlogId);
        }

        List<UserStory> userStories = userStoryRepository.findByProductBacklogId(backlogId);

        for (UserStory userStory : userStories) {
            userStory.calculateWsjfScore();
        }

        userStoryRepository.saveAll(userStories);
        log.info("Scores WSJF recalculés pour {} User Stories", userStories.size());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> searchUserStoriesByTitle(String title) {
        log.info("Recherche de User Stories par titre: {}", title);

        List<UserStory> userStories = userStoryRepository.findByTitleContainingIgnoreCase(title);
        return userStoryMapper.toResponseDTOList(userStories);
    }
}