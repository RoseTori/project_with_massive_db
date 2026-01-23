package com.db.db.services.impl;

import com.db.db.models.Department;
import com.db.db.repositories.DepartmentRepository;
import com.db.db.services.interfaces.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository  departmentRepository;

    @Override
    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Optional<Department> findById(String id) {
        return departmentRepository.findById(id);
    }

    @Override
    public Page<Department> findAll(Pageable pageable) {
        return departmentRepository.findAll(pageable);
    }

    @Override
    public boolean isExists(String id) {
        return departmentRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        departmentRepository.deleteById(id);
    }
}
