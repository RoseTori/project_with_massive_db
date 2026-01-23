package com.db.db.services.interfaces;


import com.db.db.dtos.responses.DeptEmpResponseDTO;
import com.db.db.models.DeptEmp;
import com.db.db.models.DeptEmpId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DeptEmpService {

    DeptEmp save(DeptEmp deptEmp);

    Optional<DeptEmp> findById(DeptEmpId id);

    Page<DeptEmp> findAll(Pageable pageable);

    boolean isExists(DeptEmpId id);

    void deleteById(DeptEmpId id);
}
