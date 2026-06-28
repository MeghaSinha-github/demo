package com.example.student_management.dto;

import lombok.Data;

import java.util.List;

@Data
public class DepartmentDto {
    private String departmentName;

    private String departmentCode;

    private List<StudentDto> students;
}
