package com.db.db.repositories;

import com.db.db.models.Salary;
import com.db.db.models.SalaryId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaryRepository extends JpaRepository<Salary, SalaryId> {
}
