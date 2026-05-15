package com.agile.project.mapper;

import com.agile.project.dto.request.ProductBacklogRequestDTO;
import com.agile.project.dto.response.ProductBacklogResponseDTO;
import com.agile.project.entity.ProductBacklog;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductBacklogMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "epics", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    ProductBacklog toEntity(ProductBacklogRequestDTO requestDTO);


    @Mapping(target = "totalEpics", expression = "java(productBacklog.getEpics() != null ? productBacklog.getEpics().size() : 0)")
    @Mapping(target = "totalUserStories", expression = "java(productBacklog.getUserStories() != null ? productBacklog.getUserStories().size() : 0)")
    ProductBacklogResponseDTO toResponseDTO(ProductBacklog productBacklog);

    List<ProductBacklogResponseDTO> toResponseDTOList(List<ProductBacklog> productBacklogs);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "epics", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    void updateEntityFromDTO(ProductBacklogRequestDTO requestDTO, @MappingTarget ProductBacklog productBacklog);
}