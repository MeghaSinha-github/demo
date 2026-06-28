package com.example.student_management.controller;

import com.example.student_management.common.ResponseBuilder;
import com.example.student_management.common.ResponseModel;
import com.example.student_management.dto.DepartmentDto;
import com.example.student_management.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
@RequiredArgsConstructor
@Slf4j
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping("/save")
    public ResponseEntity<ResponseModel> saveDepartment(@RequestBody DepartmentDto dto) {

        try {

            log.info("Save Department API Called");

            ResponseModel response = departmentService.saveDepartment(dto);

            return ResponseBuilder.build(response);

        } catch (Exception e) {

            log.error("Exception while saving department : {}", e.getMessage(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error(e.getMessage()));
        }

    }

    @GetMapping("/find-all")
    public ResponseEntity<ResponseModel> getAllDepartments() {

        try {

            log.info("Get All Department API Called");

            ResponseModel response = departmentService.getAllDepartments();

            return ResponseBuilder.build(response);

        } catch (Exception e) {

            log.error("Exception : {}", e.getMessage(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error(e.getMessage()));
        }

    }

    @GetMapping("/find-by-id/{id}")
    public ResponseEntity<ResponseModel> getDepartmentById(@PathVariable Long id) {

        try {

            ResponseModel response = departmentService.getDepartmentById(id);

            return ResponseBuilder.build(response);

        } catch (Exception e) {

            log.error("Exception : {}", e.getMessage(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error(e.getMessage()));
        }

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseModel> updateDepartment(@PathVariable Long id,
                                                          @RequestBody DepartmentDto dto) {

        try {

            ResponseModel response = departmentService.updateDepartment(id, dto);

            return ResponseBuilder.build(response);

        } catch (Exception e) {

            log.error("Exception : {}", e.getMessage(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error(e.getMessage()));
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseModel> deleteDepartment(@PathVariable Long id) {

        try {

            ResponseModel response = departmentService.deleteDepartment(id);

            return ResponseBuilder.build(response);

        } catch (Exception e) {

            log.error("Exception : {}", e.getMessage(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error(e.getMessage()));
        }

    }

}