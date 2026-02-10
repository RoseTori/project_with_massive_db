package com.db.db.dtos.requests;

import com.db.db.models.Employee;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SalaryRequestDTO {
    private Employee empNo;
    private Integer salary;
}
