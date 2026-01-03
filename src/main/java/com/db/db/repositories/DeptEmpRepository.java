package com.db.db.repositories;

import com.db.db.models.DeptEmp;
import com.db.db.models.DeptEmpId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface DeptEmpRepository extends JpaRepository<DeptEmp, DeptEmpId> {
}
