package com.agile.project.service;

import com.agile.project.dto.request.SprintBacklogRequestDTO;
import com.agile.project.dto.response.SprintBacklogResponseDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.entity.ProductBacklog;
import com.agile.project.entity.SprintBacklog;
import com.agile.project.entity.UserStory;
import com.agile.project.exception.BadRequestException;
import com.agile.project.exception.ResourceNotFoundException;
import com.agile.project.mapper.SprintBacklogMapper;
import com.agile.project.mapper.UserStoryMapper;
import com.agile.project.repository.ProductBacklogRepository;
import com.agile.project.repository.SprintBacklogRepository;
import com.agile.project.repository.UserStoryRepository;
import com.agile.project.service.SprintBacklogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class SprintBacklogServiceImpl implements SprintBacklogService {

    private final SprintBacklogRepository sprintBacklogRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final UserStoryRepository userStoryRepository;
    private final SprintBacklogMapper sprintBacklogMapper;
    private final UserStoryMapper userStoryMapper;

    @Override
    public SprintBacklogResponseDTO createSprintBacklog(SprintBacklogRequestDTO requestDTO) {
        log.info("Création d'un nouveau Sprint Backlog: {}", requestDTO.getName());

        // Validation des dates
        if (requestDTO.getEndDate().isBefore(requestDTO.getStartDate())) {
            throw new BadRequestException("La date de fin doit être après la date de début");
        }

        ProductBacklog productBacklog = productBacklogRepository.findById(requestDTO.getProductBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", requestDTO.getProductBacklogId()));

        if (sprintBacklogRepository.existsByName(requestDTO.getName())) {
            throw new BadRequestException("Un Sprint Backlog avec ce nom existe déjà");
        }

        SprintBacklog sprintBacklog = sprintBacklogMapper.toEntity(requestDTO);
        sprintBacklog.setProductBacklog(productBacklog);

        SprintBacklog savedSprint = sprintBacklogRepository.save(sprintBacklog);
        log.info("Sprint Backlog créé avec succès: ID = {}", savedSprint.getId());

        return sprintBacklogMapper.toResponseDTO(savedSprint);
    }

    @Override
    @Transactional(readOnly = true)
    public SprintBacklogResponseDTO getSprintBacklogById(Long id) {
        log.info("Récupération du Sprint Backlog avec ID: {}", id);

        SprintBacklog sprintBacklog = sprintBacklogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", id));

        return sprintBacklogMapper.toResponseDTO(sprintBacklog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintBacklogResponseDTO> getAllSprintBacklogs() {
        log.info("Récupération de tous les Sprint Backlogs");

        List<SprintBacklog> sprints = sprintBacklogRepository.findAll();
        return sprintBacklogMapper.toResponseDTOList(sprints);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintBacklogResponseDTO> getSprintBacklogsByProductBacklogId(Long productBacklogId) {
        log.info("Récupération des Sprint Backlogs du Product Backlog ID: {}", productBacklogId);

        if (!productBacklogRepository.existsById(productBacklogId)) {
            throw new ResourceNotFoundException("Product Backlog", productBacklogId);
        }

        List<SprintBacklog> sprints = sprintBacklogRepository.findByProductBacklogId(productBacklogId);
        return sprintBacklogMapper.toResponseDTOList(sprints);
    }

    @Override
    public SprintBacklogResponseDTO updateSprintBacklog(Long id, SprintBacklogRequestDTO requestDTO) {
        log.info("Mise à jour du Sprint Backlog ID: {}", id);

        SprintBacklog sprintBacklog = sprintBacklogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", id));

        if (requestDTO.getEndDate().isBefore(requestDTO.getStartDate())) {
            throw new BadRequestException("La date de fin doit être après la date de début");
        }

        ProductBacklog productBacklog = productBacklogRepository.findById(requestDTO.getProductBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", requestDTO.getProductBacklogId()));

        if (!sprintBacklog.getName().equals(requestDTO.getName()) &&
                sprintBacklogRepository.existsByName(requestDTO.getName())) {
            throw new BadRequestException("Un Sprint Backlog avec ce nom existe déjà");
        }

        sprintBacklogMapper.updateEntityFromDTO(requestDTO, sprintBacklog);
        sprintBacklog.setProductBacklog(productBacklog);

        SprintBacklog updatedSprint = sprintBacklogRepository.save(sprintBacklog);
        log.info("Sprint Backlog mis à jour avec succès: ID = {}", id);

        return sprintBacklogMapper.toResponseDTO(updatedSprint);
    }

    @Override
    public void deleteSprintBacklog(Long id) {
        log.info("Suppression du Sprint Backlog ID: {}", id);

        if (!sprintBacklogRepository.existsById(id)) {
            throw new ResourceNotFoundException("Sprint Backlog", id);
        }

        sprintBacklogRepository.deleteById(id);
        log.info("Sprint Backlog supprimé avec succès: ID = {}", id);
    }

    @Override
    public SprintBacklogResponseDTO addUserStoryToSprint(Long sprintId, Long userStoryId) {
        log.info("Ajout de la User Story ID {} au Sprint ID {}", userStoryId, sprintId);

        SprintBacklog sprint = sprintBacklogRepository.findById(sprintId)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", sprintId));

        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new ResourceNotFoundException("User Story", userStoryId));

        if (userStory.getSprintBacklog() != null) {
            throw new BadRequestException("Cette User Story est déjà dans un sprint");
        }

        userStory.setSprintBacklog(sprint);
        userStoryRepository.save(userStory);

        log.info("User Story ajoutée au sprint avec succès");
        return sprintBacklogMapper.toResponseDTO(sprint);
    }

    @Override
    public SprintBacklogResponseDTO removeUserStoryFromSprint(Long sprintId, Long userStoryId) {
        log.info("Retrait de la User Story ID {} du Sprint ID {}", userStoryId, sprintId);

        SprintBacklog sprint = sprintBacklogRepository.findById(sprintId)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", sprintId));

        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new ResourceNotFoundException("User Story", userStoryId));

        if (userStory.getSprintBacklog() == null || !userStory.getSprintBacklog().getId().equals(sprintId)) {
            throw new BadRequestException("Cette User Story n'est pas dans ce sprint");
        }

        userStory.setSprintBacklog(null);
        userStoryRepository.save(userStory);

        log.info("User Story retirée du sprint avec succès");
        return sprintBacklogMapper.toResponseDTO(sprint);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getUserStoriesBySprint(Long sprintId) {
        log.info("Récupération des User Stories du Sprint ID: {}", sprintId);

        SprintBacklog sprint = sprintBacklogRepository.findById(sprintId)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Backlog", sprintId));

        return userStoryMapper.toResponseDTOList(sprint.getUserStories());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintBacklogResponseDTO> getActiveSprints() {
        log.info("Récupération des sprints actifs");

        List<SprintBacklog> sprints = sprintBacklogRepository.findActiveSprints(LocalDate.now());
        return sprintBacklogMapper.toResponseDTOList(sprints);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintBacklogResponseDTO> getCompletedSprints() {
        log.info("Récupération des sprints terminés");

        List<SprintBacklog> sprints = sprintBacklogRepository.findCompletedSprints(LocalDate.now());
        return sprintBacklogMapper.toResponseDTOList(sprints);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintBacklogResponseDTO> getUpcomingSprints() {
        log.info("Récupération des sprints à venir");

        List<SprintBacklog> sprints = sprintBacklogRepository.findUpcomingSprints(LocalDate.now());
        return sprintBacklogMapper.toResponseDTOList(sprints);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintBacklogResponseDTO> searchSprintsByName(String name) {
        log.info("Recherche de Sprint Backlogs par nom: {}", name);

        List<SprintBacklog> sprints = sprintBacklogRepository.findByNameContainingIgnoreCase(name);
        return sprintBacklogMapper.toResponseDTOList(sprints);
    }
}