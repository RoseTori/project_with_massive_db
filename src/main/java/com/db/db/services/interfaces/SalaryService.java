package com.db.db.services.interfaces;

import com.db.db.models.Salary;
import com.db.db.models.SalaryId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface SalaryService {

    Salary save(Salary salary);

    Optional<Salary> findById(SalaryId salaryId);

    Page<Salary> findAll(Pageable pageable);

    boolean isExists(SalaryId salaryId);

    void delete(SalaryId salaryId);
}
