package com.agile.project.service;

import com.agile.project.dto.request.ProductBacklogRequestDTO;
import com.agile.project.dto.response.ProductBacklogResponseDTO;

import java.util.List;


public interface ProductBacklogService {

    ProductBacklogResponseDTO createProductBacklog(ProductBacklogRequestDTO requestDTO);

    ProductBacklogResponseDTO getProductBacklogById(Long id);

    List<ProductBacklogResponseDTO> getAllProductBacklogs();

  
    ProductBacklogResponseDTO updateProductBacklog(Long id, ProductBacklogRequestDTO requestDTO);

    void deleteProductBacklog(Long id);

    List<ProductBacklogResponseDTO> searchProductBacklogsByName(String name);
}