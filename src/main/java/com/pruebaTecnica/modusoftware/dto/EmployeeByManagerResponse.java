package com.pruebaTecnica.modusoftware.dto;

import java.math.BigDecimal;
// dto employee
public record EmployeeByManagerResponse(
        String firstName,
        String lastName,
        String email,
        String title,
        int salary,
        BigDecimal commission,
        String managerFullName
) {
}
