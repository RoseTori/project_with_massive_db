package com.db.db.services.impl;

import com.db.db.dtos.requests.EmployeeRequestDTO;
import com.db.db.mapper.EmployeeMapper;
import com.db.db.models.Department;
import com.db.db.models.DeptManager;
import com.db.db.models.DeptManagerId;
import com.db.db.models.Employee;
import com.db.db.repositories.DepartmentRepository;
import com.db.db.repositories.DeptManagerRepository;
import com.db.db.repositories.EmployeeRepository;
import com.db.db.services.interfaces.DeptManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeptManagerServiceImpl implements DeptManagerService {
    private final DeptManagerRepository deptManagerRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    public DeptManager save(DeptManager deptManager) {
        return deptManagerRepository.save(deptManager);
    }

    @Override
    public Optional<DeptManager> findById(DeptManagerId deptManagerId) {
        return deptManagerRepository.findById(deptManagerId);
    }

    @Override
    public Page<DeptManager> findAll (Pageable pageable) {
        return deptManagerRepository.findAll(pageable);
    }

    @Override
    public boolean isExists(DeptManagerId deptManagerId) {
        return  deptManagerRepository.existsById(deptManagerId);
    }

    @Override
    public void delete(DeptManagerId deptManagerId) {
        deptManagerRepository.deleteById(deptManagerId);
    }

    @Override
    @Transactional
    public DeptManager createAndAssign(String deptNo, EmployeeRequestDTO employeeRequestDTO) {
        Department department = departmentRepository.findById(deptNo)
                .orElseThrow(() -> new NoSuchElementException());

        Employee employee = employeeMapper.toEntity(employeeRequestDTO);
        Employee savedEmployee = employeeRepository.save(employee);

        DeptManagerId managerId = new DeptManagerId(savedEmployee.getId(), department.getDeptNo());

        DeptManager managerAssignment = DeptManager.builder()
                .id(managerId)
                .empNo(savedEmployee)
                .deptNo(department)
                .fromDate(LocalDate.now())
                .toDate(LocalDate.of(9999, 1, 1))
                .build();

        return deptManagerRepository.save(managerAssignment);
    }

    @Override
    public DeptManager assignExisting(String deptNo, Integer empNo) {
        Department department =  departmentRepository.findById(deptNo)
                .orElseThrow(() -> new NoSuchElementException());

        Employee employee = employeeRepository.findById(empNo)
                .orElseThrow(() -> new NoSuchElementException());

        DeptManagerId managerId = new DeptManagerId(employee.getId(), department.getDeptNo());

        if(deptManagerRepository.existsById(managerId)) {
            throw new IllegalStateException("Employee with id " + empNo + " is already a manager of " + deptNo);
        }

        DeptManager assignment = DeptManager.builder()
                .id(managerId)
                .empNo(employee)
                .deptNo(department)
                .fromDate(LocalDate.now())
                .toDate(LocalDate.of(999, 1, 1))
                .build();

        return deptManagerRepository.save(assignment);


    }

}
