package com.managementsystem.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.managementsystem.backend.dto.CreateEmployeeRequest;
import com.managementsystem.backend.dto.EmployeeResponse;
import com.managementsystem.backend.dto.UpdateEmployeeRequest;

public interface EmployeeService {
    Page<EmployeeResponse> getAll(String search, Pageable pageable);

    EmployeeResponse getById(Long id);

    EmployeeResponse create(CreateEmployeeRequest request);

    EmployeeResponse update(Long id, UpdateEmployeeRequest request);

    void delete(Long id);
}
