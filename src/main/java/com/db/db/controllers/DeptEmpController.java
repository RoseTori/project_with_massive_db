package com.db.db.controllers;

import com.db.db.dtos.requests.DeptEmpRequestDTO;
import com.db.db.dtos.requests.DeptEmpUpdateDTO;
import com.db.db.dtos.responses.DeptEmpResponseDTO;
import com.db.db.mapper.DeptEmpMapper;
import com.db.db.models.DeptEmp;
import com.db.db.models.DeptEmpId;
import com.db.db.repositories.DeptEmpRepository;
import com.db.db.services.interfaces.DeptEmpService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController("/api/DeptEmp")
@RequiredArgsConstructor
public class DeptEmpController {

    private final DeptEmpMapper deptEmpMapper;
    private final DeptEmpService deptEmpService;
    private final DeptEmpRepository deptEmpRepository;

    @PostMapping
    public ResponseEntity<DeptEmpResponseDTO> create(@RequestBody DeptEmpRequestDTO deptEmp) {
        DeptEmp entity = deptEmpMapper.toEntity(deptEmp);
        DeptEmp saved = deptEmpService.save(entity);
        DeptEmpResponseDTO savedDTO = deptEmpMapper.toResponse(saved);
        return new ResponseEntity<>(savedDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeptEmpResponseDTO> findById(@PathVariable("id") DeptEmpId id) {
        Optional<DeptEmp> found = deptEmpService.findById(id);
        return found.map(result -> {
            DeptEmpResponseDTO dto = deptEmpMapper.toResponse(result);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/")
    public ResponseEntity<Page<DeptEmpResponseDTO>> listAll(Pageable pageable) {
        Page<DeptEmp> found = deptEmpService.findAll(pageable);
        Page<DeptEmpResponseDTO> dtoPage = found.map(deptEmpMapper::toResponse);
        return  new ResponseEntity<>(dtoPage, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeptEmpResponseDTO> update(@PathVariable("id") DeptEmpId id, @RequestBody DeptEmpUpdateDTO deptEmp) {
        return deptEmpService.findById(id)
                .map(existingDeptEmp -> {
                    deptEmpMapper.updateEntity(deptEmp, existingDeptEmp);
                    DeptEmp saved = deptEmpService.save(existingDeptEmp);
                    DeptEmpResponseDTO savedDTO = deptEmpMapper.toResponse(saved);
                    return new ResponseEntity<>(savedDTO, HttpStatus.OK);
                }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping
    public ResponseEntity<DeptEmpResponseDTO> delete(@PathVariable("id") DeptEmpId id) {
        if (!deptEmpRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        deptEmpService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
