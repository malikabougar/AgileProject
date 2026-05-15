package com.agile.project.service;

import com.agile.project.dto.request.EpicRequestDTO;
import com.agile.project.dto.response.EpicResponseDTO;

import java.util.List;


public interface EpicService {

    EpicResponseDTO createEpic(EpicRequestDTO requestDTO);

    EpicResponseDTO getEpicById(Long id);


    List<EpicResponseDTO> getAllEpics();


    List<EpicResponseDTO> getEpicsByProductBacklogId(Long productBacklogId);


    EpicResponseDTO updateEpic(Long id, EpicRequestDTO requestDTO);


    void deleteEpic(Long id);

    List<com.agile.project.dto.response.UserStoryResponseDTO> getUserStoriesByEpicId(Long epicId);

    List<EpicResponseDTO> searchEpicsByTitle(String title);
}