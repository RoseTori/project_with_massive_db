package com.db.db.controllers;

import com.db.db.dtos.requests.EmployeeRequestDTO;
import com.db.db.dtos.requests.EmployeeUpdateDTO;
import com.db.db.dtos.responses.EmployeeResponseDTO;
import com.db.db.mapper.EmployeeMapper;
import com.db.db.models.Employee;
import com.db.db.repositories.EmployeeRepository;
import com.db.db.services.interfaces.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;


    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> create(@RequestBody EmployeeRequestDTO employeeRequestDTO) {
        Employee employee = employeeMapper.toEntity(employeeRequestDTO);
        employeeService.save(employee);
        EmployeeResponseDTO dto = employeeMapper.toResponse(employee);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> readById(@PathVariable("id") Integer id) {
        Optional<Employee> found = employeeService.findById(id);
        return found.map(result -> {
            EmployeeResponseDTO dto = employeeMapper.toResponse(result);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeResponseDTO>> readAll(Pageable pageable) {
        Page<Employee> found = employeeService.findAll(pageable);
        Page<EmployeeResponseDTO> dto = found.map(employeeMapper::toResponse);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> update(@PathVariable("id") Integer id, @RequestBody EmployeeUpdateDTO employeeUpdateDTO) {
        return employeeService.findById(id)
                .map(currentEntity -> {
                    employeeMapper.updateEntity(employeeUpdateDTO, currentEntity);
                    Employee savedEmployee = employeeService.save(currentEntity);
                    EmployeeResponseDTO dto = employeeMapper.toResponse(savedEmployee);
                    return new ResponseEntity<>(dto, HttpStatus.OK);
                }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        if(!employeeService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        employeeService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
