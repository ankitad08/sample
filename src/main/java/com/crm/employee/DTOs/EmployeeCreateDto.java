package com.crm.employee.DTOs;

import com.crm.employee.enums.EmployeeStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeCreateDto {
    private String name;
    private String email;
    private String phone;
    private String designation;
    private EmployeeStatus status;
    private LocalDate joiningDate;
    private BigDecimal salary;
    private String username;
    private String password;

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }
}