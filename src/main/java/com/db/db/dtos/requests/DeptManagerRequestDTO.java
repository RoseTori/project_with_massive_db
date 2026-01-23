package com.db.db.dtos.requests;

import com.db.db.models.Department;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DeptManagerRequestDTO {
    private Department deptNo;
}
