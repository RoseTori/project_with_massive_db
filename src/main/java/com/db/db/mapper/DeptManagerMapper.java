package com.db.db.mapper;

import com.db.db.dtos.requests.DeptManagerRequestDTO;
import com.db.db.dtos.requests.DeptManagerUpdateDTO;
import com.db.db.dtos.responses.DeptManagerResponseDTO;
import com.db.db.models.DeptManager;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring")
public interface DeptManagerMapper {

    DeptManager toEntity(DeptManagerUpdateDTO dto);

    DeptManager toEntity(DeptManagerRequestDTO dto);

    void updateEntity(DeptManagerUpdateDTO dto, @MappingTarget DeptManager entity);

    DeptManagerResponseDTO toResponse(DeptManager entity);
}
