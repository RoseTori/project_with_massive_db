package com.db.db.services.impl;

import com.db.db.models.DeptEmp;
import com.db.db.models.DeptEmpId;
import com.db.db.repositories.DeptEmpRepository;
import com.db.db.services.interfaces.DeptEmpService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeptEmpServiceImpl implements DeptEmpService {

    private final DeptEmpRepository deptEmpRepository;

    @Override
    public DeptEmp save(DeptEmp deptEmp) {
        return deptEmpRepository.save(deptEmp);
    }

    @Override
    public Optional<DeptEmp> findById(DeptEmpId deptEmpId) {
        return deptEmpRepository.findById(deptEmpId);
    }


    @Override
    public Page<DeptEmp> findAll(Pageable pageable) {
        return deptEmpRepository.findAll(pageable);
    }

    @Override
    public boolean isExists(DeptEmpId deptEmpId) {
        return  deptEmpRepository.existsById(deptEmpId);
    }

    @Override
    public void deleteById(DeptEmpId id) {
        deptEmpRepository.deleteById(id);
    }

}
