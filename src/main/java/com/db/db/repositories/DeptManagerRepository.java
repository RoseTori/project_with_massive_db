package com.db.db.repositories;

import com.db.db.models.DeptManager;
import com.db.db.models.DeptManagerId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeptManagerRepository extends JpaRepository<DeptManager, DeptManagerId> {
}
