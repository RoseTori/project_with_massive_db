package com.db.db.services.interfaces;

import com.db.db.models.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface EmployeeService {
    Employee save(Employee employee);

    Optional<Employee> findById(Integer id);

    Page<Employee> findAll(Pageable pageable);

    boolean isExists(Integer id);

    void delete(Integer id);
}
