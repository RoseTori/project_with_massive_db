package com.db.db.mapper;

import com.db.db.dtos.requests.DeptEmpRequestDTO;
import com.db.db.dtos.requests.DeptEmpUpdateDTO;
import com.db.db.dtos.responses.DeptEmpResponseDTO;
import com.db.db.models.DeptEmp;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring")
public interface DeptEmpMapper {

    DeptEmp toEntity(DeptEmpRequestDTO dto);

    DeptEmp toEntity(DeptEmpUpdateDTO dto);

    void updateEntity(DeptEmpUpdateDTO dto, @MappingTarget DeptEmp entity);

    DeptEmpResponseDTO toResponse(DeptEmp entity);
}
