package com.db.db.controllers;

import com.db.db.models.DeptEmp;
import com.db.db.models.DeptEmpId;
import com.db.db.repositories.DeptEmpRepository;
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
    private final DeptEmpRepository deptEmpRepository;

    @PostMapping
    public ResponseEntity<DeptEmp> create(@RequestBody DeptEmp deptEmp) {
        DeptEmp saved = deptEmpRepository.save(deptEmp);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeptEmp> findById(@PathVariable("id") DeptEmpId id) {
        Optional<DeptEmp> found = deptEmpRepository.findById(id);
        return found.map(result -> {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<DeptEmp>> listAll(Pageable pageable) {
        return new ResponseEntity<>(deptEmpRepository.findAll(pageable), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<DeptEmp> update(@PathVariable("id") DeptEmpId id, @RequestBody DeptEmp deptEmp) {

        DeptEmp existing = deptEmpRepository.findById(id).orElse(null);


        DeptEmp newDep = deptEmpRepository.save(deptEmp);
        return new  ResponseEntity<>(newDep, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<DeptEmp> delete(@PathVariable("id") DeptEmpId id) {
        if (!deptEmpRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        deptEmpRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
