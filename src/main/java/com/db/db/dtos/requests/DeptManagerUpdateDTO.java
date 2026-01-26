package com.db.db.dtos.requests;

import com.db.db.models.Department;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DeptManagerUpdateDTO {
    private Department deptNo;
    private LocalDate toDate;
}
