package com.db.db.dtos.responses;

import com.db.db.models.Employee;
import com.db.db.models.TitleId;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

public class TitleResponseDTO {

    private TitleId id;
    private Employee empNo;
    private LocalDate toDate;

}
