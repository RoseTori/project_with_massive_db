package com.db.db.mapper;


import com.db.db.dtos.requests.DepartmentRequestDTO;
import com.db.db.dtos.requests.DepartmentUpdateDTO;
import com.db.db.dtos.responses.DepartmentResponseDTO;
import com.db.db.models.Department;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring")
public interface DepartmentMapper {

    Department toEntity(DepartmentRequestDTO dto);

    Department toEntity(DepartmentUpdateDTO dto);

    void updateEntity(DepartmentUpdateDTO dto, @MappingTarget Department entity);

    DepartmentResponseDTO toResponse(Department entity);


}
