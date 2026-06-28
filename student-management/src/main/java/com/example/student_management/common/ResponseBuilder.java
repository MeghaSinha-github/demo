package com.example.student_management.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseBuilder {

    private ResponseBuilder() {
    }

    public static ResponseEntity<ResponseModel> build(ResponseModel response) {

        return switch (response.getStatusCode()) {
            case HttpStatusConstants.CREATED ->
                    ResponseEntity.status(HttpStatus.CREATED).body(response);

            case HttpStatusConstants.BAD_REQUEST ->
                    ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

            case HttpStatusConstants.NOT_FOUND ->
                    ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

            case HttpStatusConstants.UNAUTHORIZED ->
                    ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);

            case HttpStatusConstants.INTERNAL_SERVER_ERROR ->
                    ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

            default ->
                    ResponseEntity.ok(response);
        };
    }

}