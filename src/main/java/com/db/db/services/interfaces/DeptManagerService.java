package com.db.db.services.interfaces;

import com.db.db.dtos.requests.EmployeeRequestDTO;
import com.db.db.models.DeptManager;
import com.db.db.models.DeptManagerId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DeptManagerService {

    DeptManager save(DeptManager deptManager);

    DeptManager createAndAssign(String deptNo, EmployeeRequestDTO employeeRequestDTO);

    DeptManager assignExisting(String deptNo, Integer empNo);

    Optional<DeptManager> findById(DeptManagerId managerId);

    Page<DeptManager> findAll(Pageable pageable);

    boolean isExists(DeptManagerId deptManagerId);

    void delete(DeptManagerId managerId);

}
