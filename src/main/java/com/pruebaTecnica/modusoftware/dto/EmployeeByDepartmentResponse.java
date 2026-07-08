package com.pruebaTecnica.modusoftware.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
//
public record EmployeeByDepartmentResponse(
        int employeeId,
        String fullName,
        @JsonFormat(pattern = "dd/MM/yyyy") LocalDate hireDate,
        String title,
        int salary,
        String departmentName
) {
}
