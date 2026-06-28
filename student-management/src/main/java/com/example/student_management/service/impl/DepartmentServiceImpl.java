package com.example.student_management.service.impl;

import com.example.student_management.common.ResponseModel;
import com.example.student_management.dto.DepartmentDto;
import com.example.student_management.dto.StudentDto;
import com.example.student_management.model.Department;
import com.example.student_management.exception.DuplicateResourceException;
import com.example.student_management.exception.ResourceNotFoundException;
import com.example.student_management.model.Student;
import com.example.student_management.repository.DepartmentRepository;
import com.example.student_management.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public ResponseModel saveDepartment(DepartmentDto dto) {

        if (departmentRepository.existsByDepartmentCode(dto.getDepartmentCode())) {
            return ResponseModel.alreadyExists("Department already exists.");
        }

        Department department = new Department();

        department.setDepartmentName(dto.getDepartmentName());
        department.setDepartmentCode(dto.getDepartmentCode());

        List<Student> studentList = new ArrayList<>();

        if (dto.getStudents() != null) {

            for (StudentDto studentDto : dto.getStudents()) {

                Student student = new Student();

                student.setName(studentDto.getName());
                student.setEmail(studentDto.getEmail());
                student.setAge(studentDto.getAge());
                student.setMobile(studentDto.getMobile());

                // Establish relationship
                student.setDepartment(department);

                studentList.add(student);
            }
        }

        department.setStudents(studentList);

        departmentRepository.save(department);

        return ResponseModel.created(
                "Department and Students saved successfully.",
                department
        );
    }

    @Override
    public ResponseModel getAllDepartments() {

        log.info("Fetching all departments");

        List<Department> departmentList = departmentRepository.findAll();

        if (departmentList.isEmpty()) {
            return ResponseModel.dataNotFound("No Department Found.");
        }

        return ResponseModel.success("Department List", departmentList);
    }

    @Override
    public ResponseModel getDepartmentById(Long id) {

        log.info("Fetching Department By Id : {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with Id : " + id));

        return ResponseModel.success("Department Found", department);
    }

    @Override
    public ResponseModel updateDepartment(Long id, DepartmentDto dto) {

        log.info("Updating Department : {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with Id : " + id));

        department.setDepartmentName(dto.getDepartmentName());
        department.setDepartmentCode(dto.getDepartmentCode());

        departmentRepository.save(department);

        return ResponseModel.success("Department Updated Successfully.", department);
    }

    @Override
    public ResponseModel deleteDepartment(Long id) {

        log.info("Deleting Department : {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with Id : " + id));

        departmentRepository.delete(department);

        return ResponseModel.success("Department Deleted Successfully.");
    }

}