package com.db.db.services.interfaces;

import com.db.db.models.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DepartmentService {

    Department save(Department department);

    Optional<Department> findById(String id);

    Page<Department> findAll(Pageable pageable);

    boolean isExists(String id);

    void deleteById(String id);
}
