package com.example.student_management.service;

import com.example.student_management.common.ResponseModel;
import com.example.student_management.dto.DepartmentDto;

public interface DepartmentService {

    ResponseModel saveDepartment(DepartmentDto dto);

    ResponseModel getAllDepartments();

    ResponseModel getDepartmentById(Long id);

    ResponseModel updateDepartment(Long id, DepartmentDto dto);

    ResponseModel deleteDepartment(Long id);

}
