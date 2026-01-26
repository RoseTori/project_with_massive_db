package com.db.db.dtos.requests;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EmployeeRequestDTO {
    private LocalDate birthDate;
    private String firstName;
    private String lastName;
    private String gender;
}
