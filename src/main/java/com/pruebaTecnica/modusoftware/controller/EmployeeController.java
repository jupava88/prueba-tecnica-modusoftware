package com.pruebaTecnica.modusoftware.controller;

import com.pruebaTecnica.modusoftware.dto.EmployeeByDepartmentResponse;
import com.pruebaTecnica.modusoftware.dto.EmployeeByManagerResponse;
import com.pruebaTecnica.modusoftware.service.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{departmentId}")
    public ResponseEntity<List<EmployeeByDepartmentResponse>> findByDepartment(
            @PathVariable @NotBlank String departmentId) {
        return employeeService.findByDepartment(departmentId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @GetMapping
    public ResponseEntity<List<EmployeeByManagerResponse>> findByTitleAndManager(
            @RequestParam @NotBlank String title,

            @RequestParam @Positive int managerId) {
        return employeeService.findByTitleAndManager(title, managerId)

                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

//    @PostMapping
//    public ResponseEntity<> create(@Valid @RequestBody ProductRequest productRequest) {
//        = productService.create(productRequest);
//        return ResponseEntity.status(HttpStatus.CREATED).body(productResponse);
//    }



}
