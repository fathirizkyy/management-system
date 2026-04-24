package com.managementsystem.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateEmployeeRequest {
 private String fullName;

    @Email(message = "Invalid email format")
    private String email;

    private String phone;

    private String position;

    @Positive(message = "Salary must be positive")
    private BigDecimal salary;

    private LocalDate hireDate;

    private MultipartFile profilePicture; // optional update file
}
