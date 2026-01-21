package com.db.db.dtos.responses;

import com.db.db.models.DeptEmp;
import com.db.db.models.DeptManager;
import lombok.*;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DepartmentResponseDTO {
    private String deptNo;
    private String deptName;
    private Set<DeptEmp> deptEmps;
    private Set<DeptManager> deptManagers;
}
