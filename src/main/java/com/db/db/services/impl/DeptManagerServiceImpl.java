package com.db.db.services.impl;

import com.db.db.models.DeptManager;
import com.db.db.models.DeptManagerId;
import com.db.db.models.Employee;
import com.db.db.repositories.DeptManagerRepository;
import com.db.db.services.interfaces.DeptManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeptManagerServiceImpl implements DeptManagerService {
    private final DeptManagerRepository deptManagerRepository;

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

}
