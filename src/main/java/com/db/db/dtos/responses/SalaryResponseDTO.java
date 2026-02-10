package com.db.db.dtos.responses;

import com.db.db.models.Employee;
import com.db.db.models.SalaryId;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

public class SalaryResponseDTO {
    private Employee empNo;
    private Integer salary;
    private LocalDate toDate;
}
