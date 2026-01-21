package com.db.db.controllers;

import com.db.db.dtos.requests.DepartmentRequestDTO;
import com.db.db.dtos.requests.DepartmentUpdateDTO;
import com.db.db.dtos.responses.DepartmentResponseDTO;
import com.db.db.mapper.DepartmentMapper;
import com.db.db.models.Department;
import com.db.db.repositories.DepartmentRepository;
import com.db.db.services.interfaces.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController("/api/department")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResponseDTO> save(@RequestBody DepartmentRequestDTO department) {

        Department entity = departmentMapper.toEntity(department);
        entity = departmentRepository.save(entity);
        DepartmentResponseDTO dto = departmentMapper.toResponse(entity);

        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> findById(@PathVariable("id") String id) {
        Optional<Department> department = departmentRepository.findById(id);
        return department.map(result -> {
            DepartmentResponseDTO dto = departmentMapper.toResponse(result);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<DepartmentResponseDTO>> listAll(Pageable pageable) {
        Page<Department> found = departmentRepository.findAll(pageable);
        Page<DepartmentResponseDTO> dtoPage = found.map(departmentMapper::toResponse);
        return new ResponseEntity<>(dtoPage, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> update(@PathVariable("id") String id, @RequestBody DepartmentUpdateDTO department) {

        return departmentRepository.findById(id)
                .map(existingEntity -> {
                    departmentMapper.updateEntity(department, existingEntity);
                    Department savedDepartment = departmentRepository.save(existingEntity);
                    DepartmentResponseDTO dto = departmentMapper.toResponse(savedDepartment);
                    return new ResponseEntity<>(dto, HttpStatus.OK);
                }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> delete(@PathVariable("id") String id) {
        if (!departmentRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        departmentRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
