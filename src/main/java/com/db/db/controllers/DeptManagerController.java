package com.db.db.controllers;

import com.db.db.dtos.requests.DepartmentRequestDTO;
import com.db.db.dtos.requests.DepartmentUpdateDTO;
import com.db.db.dtos.requests.DeptManagerUpdateDTO;
import com.db.db.dtos.requests.EmployeeRequestDTO;
import com.db.db.dtos.responses.DeptManagerResponseDTO;
import com.db.db.mapper.DeptManagerMapper;
import com.db.db.models.DeptManager;
import com.db.db.models.DeptManagerId;
import com.db.db.services.interfaces.DeptManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/deptManager")
public class DeptManagerController {
    private final DeptManagerService deptManagerService;
    private final DeptManagerMapper deptManagerMapper;

    @PostMapping("/department/{deptNo}/managers")
    public ResponseEntity<DeptManagerResponseDTO> createEmployeeAndAssignAsManager(
            @PathVariable("deptNo") String deptNo,
            @RequestBody EmployeeRequestDTO employeeDTO) {

        DeptManager savedAssignment = deptManagerService.createAndAssign(deptNo, employeeDTO);

        return new ResponseEntity<>(deptManagerMapper.toResponse(savedAssignment), HttpStatus.CREATED);
    }

    @PostMapping("/{deptNo}/managers/{empNo}")
    public ResponseEntity<DeptManagerResponseDTO> assignExistingEmployeeAsManager(
            @PathVariable("deptNo") String deptNo,
            @PathVariable("id") Integer Id) {
        DeptManager saved = deptManagerService.assignExisting(deptNo, Id);
        return new ResponseEntity<>(deptManagerMapper.toResponse(saved), HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<DeptManagerResponseDTO> readById(@PathVariable("id") DeptManagerId id) {
        Optional<DeptManager> deptManager = deptManagerService.findById(id);
        return deptManager.map(result -> {
            DeptManagerResponseDTO found = deptManagerMapper.toResponse(result);
            return new ResponseEntity<>(found, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<DeptManagerResponseDTO>> readAll(Pageable pageable) {
        Page<DeptManager> deptManagers = deptManagerService.findAll(pageable);
        Page<DeptManagerResponseDTO> dto = deptManagers.map(deptManagerMapper::toResponse);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeptManagerResponseDTO> update(@PathVariable("id") DeptManagerId id, @RequestBody DeptManagerUpdateDTO department) {
        return deptManagerService.findById(id)
                .map(existingDeptManager -> {
                    deptManagerMapper.updateEntity(department, existingDeptManager);
                    DeptManager savedDeptManager = deptManagerService.save(existingDeptManager);
                    DeptManagerResponseDTO dto  = deptManagerMapper.toResponse(savedDeptManager);
                    return new ResponseEntity<>(dto, HttpStatus.OK);
                }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody DeptManagerId id) {
        if(!deptManagerService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        deptManagerService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }




}
