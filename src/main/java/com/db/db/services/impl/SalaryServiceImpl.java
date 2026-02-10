package com.db.db.services.impl;

import com.db.db.models.Salary;
import com.db.db.models.SalaryId;
import com.db.db.repositories.SalaryRepository;
import com.db.db.services.interfaces.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class SalaryServiceImpl implements SalaryService {
    private final SalaryRepository salaryRepository;

    @Override
    public Salary save(Salary salary) {
        return salaryRepository.save(salary);
    }

    @Override
    public Optional<Salary> findById(SalaryId  salaryId) {
        return salaryRepository.findById(salaryId);
    }

    @Override
    public Page<Salary> findAll(Pageable pageable) {
        return salaryRepository.findAll(pageable);
    }

    @Override
    public boolean isExists(SalaryId salaryId) {
        return salaryRepository.existsById(salaryId);
    }

    @Override
    public void delete(SalaryId salaryId) {
        salaryRepository.deleteById(salaryId);
    }
}
