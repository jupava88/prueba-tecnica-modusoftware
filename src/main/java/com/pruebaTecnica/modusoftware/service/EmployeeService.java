package com.pruebaTecnica.modusoftware.service;

import com.pruebaTecnica.modusoftware.dto.EmployeeByDepartmentResponse;
import com.pruebaTecnica.modusoftware.dto.EmployeeByManagerResponse;
import com.pruebaTecnica.modusoftware.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Optional<List<EmployeeByDepartmentResponse>> findByDepartment(String departmentId) {
        if (!employeeRepository.departmentExists(departmentId)) {
            return Optional.empty();
        }
        return Optional.of(employeeRepository.findByDepartment(departmentId));
    }

    public Optional<List<EmployeeByManagerResponse>> findByTitleAndManager(
            String title,
            int managerId
    ) {
        if (!employeeRepository.titleExists(title)
                || !employeeRepository.managerExists(managerId)) {
            return Optional.empty();
        }
        return Optional.of(employeeRepository.findByTitleAndManager(title, managerId));
    }
}
