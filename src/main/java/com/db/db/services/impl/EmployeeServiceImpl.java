package com.db.db.services.impl;

import com.db.db.models.Employee;
import com.db.db.repositories.DeptEmpRepository;
import com.db.db.repositories.EmployeeRepository;
import com.db.db.services.interfaces.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public Employee save(Employee employee) {
        return  employeeRepository.save(employee);
    }

    @Override
    public Optional<Employee> findById(Integer id) {
        return employeeRepository.findById(id);
    }

    @Override
    public Page<Employee> findAll (Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }

    @Override
    public boolean  isExists(Integer id) {
        return employeeRepository.existsById(id);
    }

    @Override
    public void delete(Integer id) {
        employeeRepository.deleteById(id);
    }
}
