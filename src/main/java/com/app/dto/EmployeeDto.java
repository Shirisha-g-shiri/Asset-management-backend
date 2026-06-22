package com.app.dto;

import com.app.enums.Department;
import com.app.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record EmployeeDto(
        int id,
        String email,
        String mobileNo,
        String name,
        Department department,
        Long noOfAsset
) {
}
