package com.example.student_management.common;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Collections;

import org.springframework.http.HttpStatus;

@Setter
@Getter
@Builder
public class ResponseModel {

    protected String statusCode;
    protected String message;
    protected String status;
    protected Object data;

    public ResponseModel() {

    }

    public ResponseModel(String status, String statusCode, String message) {
        this.statusCode = statusCode;
        this.message = message;
        this.status = status;
    }

    public ResponseModel(String status, String statusCode, String message, Object data) {
        this.statusCode = statusCode;
        this.message = message;
        this.status = status;
        this.data = data;
    }

    public static ResponseModel error(String status, String statusCode, String message) {
        return new ResponseModel(status, statusCode, message);
    }

    public static ResponseModel badRequest(String message, Object data) {
        return new ResponseModel("Bad Request.", "400", message, data);
    }

    public static ResponseModel notFound(String message) {
        return new ResponseModel(MessageConstants.NOT_FOUND, HttpStatusConstants.NOT_FOUND, message, null);
    }

    public static ResponseModel failure(String message) {
        return new ResponseModel("Failed", "500", message, null);
    }

    public static ResponseModel partialSuccess(String message, Object data) {
        return new ResponseModel(MessageConstants.PARTIAL_SUCCESS, String.valueOf(HttpStatus.MULTI_STATUS.value()), message, data);
    }

    public static ResponseModel ok() {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, "Success");
    }

    public static ResponseModel ok(String message) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, message);
    }

    public static ResponseModel ok(Object data) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, "Success", data);
    }

    public static ResponseModel ok(String message, Object data) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, message, data);
    }

    public static ResponseModel success(String message, Object data) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, message, data);
    }

    public static ResponseModel success(String message) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, message, null);
    }

    public static ResponseModel created(String message, Object data) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.CREATED, message, data);
    }

    public static ResponseModel error(String message) {
        return new ResponseModel(MessageConstants.FAILED, HttpStatusConstants.INTERNAL_SERVER_ERROR, message);
    }

    public static ResponseModel alreadyExists(String message) {
        return new ResponseModel(MessageConstants.ALREADY_EXISTS, HttpStatusConstants.ALREADY_EXISTS, message);
    }

    public static ResponseModel error(String statusCode, String message) {
        return new ResponseModel(MessageConstants.FAILED, statusCode, message);
    }

    public static ResponseModel internalServerError(String message) {
        return new ResponseModel(MessageConstants.FAILED, HttpStatusConstants.INTERNAL_SERVER_ERROR, message);
    }

    public static ResponseModel dataNotFound(String message) {
        return new ResponseModel(MessageConstants.SUCCESS, HttpStatusConstants.OK, message, Collections.emptyList());
    }
}
