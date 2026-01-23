package com.db.db.dtos.responses;

import com.db.db.models.Department;
import com.db.db.models.DeptManagerId;
import com.db.db.models.Employee;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DeptManagerResponseDTO {
    private DeptManagerId id;
    private Employee empNo;
    private Department deptNo;
    private LocalDate fromDate;
    private LocalDate toDate;
}
