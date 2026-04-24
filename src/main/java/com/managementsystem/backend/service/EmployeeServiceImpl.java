package com.managementsystem.backend.service;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.managementsystem.backend.dto.CreateEmployeeRequest;
import com.managementsystem.backend.dto.EmployeeResponse;
import com.managementsystem.backend.dto.UpdateEmployeeRequest;
import com.managementsystem.backend.entity.Employee;
import com.managementsystem.backend.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Value("${app.upload.dir:uploads/employee}")
    private String uploadDir;

    @Override
    public Page<EmployeeResponse> getAll(String search, Pageable pageable) {

        Page<Employee> page;

        if (search != null && !search.isBlank()) {
            page = employeeRepository.findByFullNameContainingIgnoreCase(search, pageable);
        } else {
            page = employeeRepository.findAll(pageable);
        }

        return page.map(this::mapToResponse);
    }

    @Override
    public EmployeeResponse getById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return mapToResponse(employee);
    }

    @Override
    public EmployeeResponse create(CreateEmployeeRequest request) {

        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        String filePath = null;
        if (request.getProfilePicture() != null && !request.getProfilePicture().isEmpty()) {
            filePath = saveFile(request.getProfilePicture());
        }

        Employee employee = Employee.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .position(request.getPosition())
                .salary(request.getSalary() != null ? request.getSalary() : BigDecimal.ZERO)
                .hireDate(request.getHireDate())
                .profilePicture(filePath)
                .build();

        employeeRepository.save(employee);

        return mapToResponse(employee);
    }

    @Override
    public EmployeeResponse update(Long id, UpdateEmployeeRequest request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (request.getEmail() != null && !request.getEmail().equals(employee.getEmail())) {
            if (employeeRepository.existsByEmail(request.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            employee.setEmail(request.getEmail());
        }

        if (request.getFullName() != null)
            employee.setFullName(request.getFullName());
        if (request.getPhone() != null)
            employee.setPhone(request.getPhone());
        if (request.getPosition() != null)
            employee.setPosition(request.getPosition());
        if (request.getSalary() != null)
            employee.setSalary(request.getSalary());
        if (request.getHireDate() != null)
            employee.setHireDate(request.getHireDate());

        if (request.getProfilePicture() != null && !request.getProfilePicture().isEmpty()) {
            deleteFile(employee.getProfilePicture());
            String newFile = saveFile(request.getProfilePicture());
            employee.setProfilePicture(newFile);
        }

        employeeRepository.save(employee);

        return mapToResponse(employee);
    }

    @Override
    public void delete(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        deleteFile(employee.getProfilePicture());
        employeeRepository.delete(employee);
    }

    private String saveFile(MultipartFile file) {
        try {
            File directory = new File(uploadDir);
            if (!directory.exists())
                directory.mkdirs();

            String original = file.getOriginalFilename().replaceAll("\\s+", "_");
            String filename = UUID.randomUUID() + "_" + original;
            Path path = Paths.get(uploadDir, filename);

            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("SAVE TO: " + path.toAbsolutePath());
            return uploadDir + "/" + filename;

        } catch (IOException e) {
            throw new RuntimeException("Failed to save file");
        }
    }

    private void deleteFile(String filePath) {
        if (filePath == null)
            return;

        try {
            Files.deleteIfExists(Paths.get(filePath));
        } catch (IOException e) {

        }
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .fullName(employee.getFullName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .position(employee.getPosition())
                .salary(employee.getSalary())
                .hireDate(employee.getHireDate())
                .profilePicture(employee.getProfilePicture() != null
                        ? "http://localhost:8080/" + employee.getProfilePicture()
                        : null)
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }
}
