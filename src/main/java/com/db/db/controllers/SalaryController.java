package com.db.db.controllers;

import com.db.db.dtos.requests.SalaryRequestDTO;
import com.db.db.dtos.requests.SalaryUpdateDTO;
import com.db.db.dtos.responses.SalaryResponseDTO;
import com.db.db.mapper.DepartmentMapper;
import com.db.db.mapper.SalaryMapper;
import com.db.db.models.Salary;
import com.db.db.models.SalaryId;
import com.db.db.services.interfaces.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController("/api/salary")
@RequiredArgsConstructor
public class SalaryController {
    private final SalaryService salaryService;
    private final SalaryMapper salaryMapper;
    private final DepartmentMapper departmentMapper;


    @PostMapping
    public ResponseEntity<SalaryResponseDTO> addSalary(@RequestBody SalaryRequestDTO salaryRequestDTO) {
        Salary entity = salaryMapper.toEntity(salaryRequestDTO);
        Salary saved =  salaryService.save(entity);
        SalaryResponseDTO dto = salaryMapper.toResponse(saved);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaryResponseDTO> getSalary(@PathVariable("id")SalaryId id) {
        Optional<Salary> salary = salaryService.findById(id);
        return salary.map(result -> {
            SalaryResponseDTO dto = salaryMapper.toResponse(result);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<SalaryResponseDTO>> getAllSalary(Pageable pageable) {
        Page<Salary> salaries = salaryService.findAll(pageable);
        Page<SalaryResponseDTO> dto = salaries.map(salaryMapper::toResponse);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


    @PutMapping("/{id}")
    public ResponseEntity<SalaryResponseDTO> updateSalary(@PathVariable("id") SalaryId salaryId, @RequestBody SalaryUpdateDTO salaryUpdateDTO) {
        return salaryService.findById(salaryId)
                .map(existingEntity -> {
                    salaryMapper.updateEntity(salaryUpdateDTO, existingEntity);
                    Salary saved = salaryService.save(existingEntity);
                    SalaryResponseDTO dto = salaryMapper.toResponse(saved);
                    return new ResponseEntity<>(dto, HttpStatus.OK);
                }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  deleteSalary(@PathVariable("id") SalaryId salaryId) {
        if(!salaryService.isExists(salaryId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        salaryService.delete(salaryId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
