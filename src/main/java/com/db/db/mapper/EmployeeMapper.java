package com.db.db.mapper;

import com.db.db.dtos.requests.EmployeeRequestDTO;
import com.db.db.dtos.requests.EmployeeUpdateDTO;
import com.db.db.dtos.responses.EmployeeResponseDTO;
import com.db.db.models.Employee;
import com.db.db.repositories.EmployeeRepository;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring")
public interface EmployeeMapper {

    Employee toEntity(EmployeeUpdateDTO dto);

    Employee toEntity(EmployeeRequestDTO dto);

    void updateEntity(EmployeeUpdateDTO dto, @MappingTarget Employee entity);

    EmployeeResponseDTO toResponse(Employee entity);
}
