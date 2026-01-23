package com.db.db.services.interfaces;

import com.db.db.models.DeptManager;
import com.db.db.models.DeptManagerId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DeptManagerService {

    DeptManager save(DeptManager deptManager);

    Optional<DeptManager> findById(DeptManagerId managerId);

    Page<DeptManager> findAll(Pageable pageable);

    boolean isExists(DeptManagerId deptManagerId);

    void delete(DeptManagerId managerId);

}
