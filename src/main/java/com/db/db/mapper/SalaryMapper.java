package com.db.db.mapper;

import com.db.db.dtos.requests.SalaryRequestDTO;
import com.db.db.dtos.requests.SalaryUpdateDTO;
import com.db.db.dtos.responses.SalaryResponseDTO;
import com.db.db.models.Employee;
import com.db.db.models.Salary;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface SalaryMapper {

    Salary toEntity(SalaryRequestDTO dto);

    Salary toEntity(SalaryUpdateDTO dto);

    void updateEntity(SalaryUpdateDTO dto, @MappingTarget Salary entity);

    SalaryResponseDTO toResponse(Salary entity);
}
