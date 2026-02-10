package com.db.db.dtos.responses;

import com.db.db.models.Department;
import com.db.db.models.DeptEmpId;
import com.db.db.models.Employee;
import lombok.*;

import java.time.LocalDate;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DeptEmpResponseDTO {

    private DeptEmpId id;
    private Employee empNo;
    private Department deptNo;
    private LocalDate fromDate;
    private LocalDate toDate;
}
