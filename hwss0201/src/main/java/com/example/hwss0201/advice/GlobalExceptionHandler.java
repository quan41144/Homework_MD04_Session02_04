package com.example.hwss0201.advice;

import com.example.hwss0201.dto.response.ApiResponse;
import com.example.hwss0201.dto.response.ApiResponseError;
import com.example.hwss0201.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseError<?>> handleResourceNotFoundException(ResourceNotFoundException e) {
        return new ResponseEntity<>(new ApiResponseError<>(
                LocalDateTime.now(),
                "Dữ liệu không tồn tại!",
                e.getMessage(),
                HttpStatus.NOT_FOUND
        ), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError<?>> handleException(Exception e) {
        return new ResponseEntity<>(new ApiResponseError<>(
                LocalDateTime.now(),
                "Đã có lỗi xảy ra!",
                e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        ), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
