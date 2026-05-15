package com.agile.project.service;

import com.agile.project.dto.request.ProductBacklogRequestDTO;
import com.agile.project.dto.response.ProductBacklogResponseDTO;
import com.agile.project.entity.ProductBacklog;
import com.agile.project.exception.BadRequestException;
import com.agile.project.exception.ResourceNotFoundException;
import com.agile.project.mapper.ProductBacklogMapper;
import com.agile.project.repository.ProductBacklogRepository;
import com.agile.project.service.ProductBacklogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductBacklogServiceImpl implements ProductBacklogService {

    private final ProductBacklogRepository productBacklogRepository;
    private final ProductBacklogMapper productBacklogMapper;

    @Override
    public ProductBacklogResponseDTO createProductBacklog(ProductBacklogRequestDTO requestDTO) {
        log.info("Création d'un nouveau Product Backlog: {}", requestDTO.getName());

        if (productBacklogRepository.existsByName(requestDTO.getName())) {
            throw new BadRequestException("Un Product Backlog avec ce nom existe déjà");
        }

        // Mapping automatique avec MapStruct
        ProductBacklog backlog = productBacklogMapper.toEntity(requestDTO);
        ProductBacklog savedBacklog = productBacklogRepository.save(backlog);

        log.info("Product Backlog créé avec succès: ID = {}", savedBacklog.getId());

        return productBacklogMapper.toResponseDTO(savedBacklog);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductBacklogResponseDTO getProductBacklogById(Long id) {
        log.info("Récupération du Product Backlog avec ID: {}", id);

        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", id));

        return productBacklogMapper.toResponseDTO(backlog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductBacklogResponseDTO> getAllProductBacklogs() {
        log.info("Récupération de tous les Product Backlogs");

        List<ProductBacklog> backlogs = productBacklogRepository.findAll();
        return productBacklogMapper.toResponseDTOList(backlogs);
    }

    @Override
    public ProductBacklogResponseDTO updateProductBacklog(Long id, ProductBacklogRequestDTO requestDTO) {
        log.info("Mise à jour du Product Backlog ID: {}", id);

        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product Backlog", id));

        if (!backlog.getName().equals(requestDTO.getName()) &&
                productBacklogRepository.existsByName(requestDTO.getName())) {
            throw new BadRequestException("Un Product Backlog avec ce nom existe déjà");
        }

        // Mise à jour avec MapStruct
        productBacklogMapper.updateEntityFromDTO(requestDTO, backlog);
        ProductBacklog updatedBacklog = productBacklogRepository.save(backlog);

        log.info("Product Backlog mis à jour avec succès: ID = {}", id);

        return productBacklogMapper.toResponseDTO(updatedBacklog);
    }

    @Override
    public void deleteProductBacklog(Long id) {
        log.info("Suppression du Product Backlog ID: {}", id);

        if (!productBacklogRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product Backlog", id);
        }

        productBacklogRepository.deleteById(id);
        log.info("Product Backlog supprimé avec succès: ID = {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductBacklogResponseDTO> searchProductBacklogsByName(String name) {
        log.info("Recherche de Product Backlogs par nom: {}", name);

        List<ProductBacklog> backlogs = productBacklogRepository.findByNameContainingIgnoreCase(name);
        return productBacklogMapper.toResponseDTOList(backlogs);
    }
}