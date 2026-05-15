package com.agile.project.service;

import com.agile.project.dto.request.EpicRequestDTO;
import com.agile.project.dto.response.EpicResponseDTO;
import com.agile.project.dto.response.UserStoryResponseDTO;
import com.agile.project.entity.Epic;
import com.agile.project.entity.ProductBacklog;
import com.agile.project.exception.BadRequestException;
import com.agile.project.exception.ResourceNotFoundException;
import com.agile.project.mapper.EpicMapper;
import com.agile.project.mapper.UserStoryMapper;
import com.agile.project.repository.EpicRepository;
import com.agile.project.repository.ProductBacklogRepository;
import com.agile.project.service.EpicService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EpicServiceImpl implements EpicService {

    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicMapper epicMapper;
    private final UserStoryMapper userStoryMapper;

    @Override
    public EpicResponseDTO createEpic(EpicRequestDTO requestDTO) {
        log.info("Création d'un nouvel Epic: {}", requestDTO.getTitle());

        ProductBacklog productBacklog = productBacklogRepository.findById(requestDTO.getProductBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", requestDTO.getProductBacklogId()));

        if (epicRepository.existsByTitle(requestDTO.getTitle())) {
            throw new BadRequestException("Un Epic avec ce titre existe déjà");
        }

        // Mapping avec MapStruct
        Epic epic = epicMapper.toEntity(requestDTO);
        epic.setProductBacklog(productBacklog); // Relation gérée manuellement

        Epic savedEpic = epicRepository.save(epic);
        log.info("Epic créé avec succès: ID = {}", savedEpic.getId());

        return epicMapper.toResponseDTO(savedEpic);
    }

    @Override
    @Transactional(readOnly = true)
    public EpicResponseDTO getEpicById(Long id) {
        log.info("Récupération de l'Epic avec ID: {}", id);

        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Epic", id));

        return epicMapper.toResponseDTO(epic);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EpicResponseDTO> getAllEpics() {
        log.info("Récupération de tous les Epics");

        List<Epic> epics = epicRepository.findAll();
        return epicMapper.toResponseDTOList(epics);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EpicResponseDTO> getEpicsByProductBacklogId(Long productBacklogId) {
        log.info("Récupération des Epics du Product Backlog ID: {}", productBacklogId);

        if (!productBacklogRepository.existsById(productBacklogId)) {
            throw new ResourceNotFoundException("Product Backlog", productBacklogId);
        }

        List<Epic> epics = epicRepository.findByProductBacklogId(productBacklogId);
        return epicMapper.toResponseDTOList(epics);
    }

    @Override
    public EpicResponseDTO updateEpic(Long id, EpicRequestDTO requestDTO) {
        log.info("Mise à jour de l'Epic ID: {}", id);

        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Epic", id));

        ProductBacklog productBacklog = productBacklogRepository.findById(requestDTO.getProductBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", requestDTO.getProductBacklogId()));

        if (!epic.getTitle().equals(requestDTO.getTitle()) &&
                epicRepository.existsByTitle(requestDTO.getTitle())) {
            throw new BadRequestException("Un Epic avec ce titre existe déjà");
        }

        // Mise à jour avec MapStruct
        epicMapper.updateEntityFromDTO(requestDTO, epic);
        epic.setProductBacklog(productBacklog); // Relation gérée manuellement

        Epic updatedEpic = epicRepository.save(epic);
        log.info("Epic mis à jour avec succès: ID = {}", id);

        return epicMapper.toResponseDTO(updatedEpic);
    }

    @Override
    public void deleteEpic(Long id) {
        log.info("Suppression de l'Epic ID: {}", id);

        if (!epicRepository.existsById(id)) {
            throw new ResourceNotFoundException("Epic", id);
        }

        epicRepository.deleteById(id);
        log.info("Epic supprimé avec succès: ID = {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> getUserStoriesByEpicId(Long epicId) {
        log.info("Récupération des User Stories de l'Epic ID: {}", epicId);

        Epic epic = epicRepository.findById(epicId)
                .orElseThrow(() -> new ResourceNotFoundException("Epic", epicId));

        return userStoryMapper.toResponseDTOList(epic.getUserStories());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EpicResponseDTO> searchEpicsByTitle(String title) {
        log.info("Recherche d'Epics par titre: {}", title);

        List<Epic> epics = epicRepository.findByTitleContainingIgnoreCase(title);
        return epicMapper.toResponseDTOList(epics);
    }
}