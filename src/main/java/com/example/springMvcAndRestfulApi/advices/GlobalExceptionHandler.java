package com.example.springMvcAndRestfulApi.advices;

import com.example.springMvcAndRestfulApi.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException exception){
//        ApiError apiError = new ApiError();
//        apiError.setStatus(HttpStatus.NOT_FOUND);
//        apiError.setMessage("Resource not found");

        ApiError apiError1 = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(exception.getMessage())
                .build();

        return buildErrorResponseEntity(apiError1);
    }

    private ResponseEntity<ApiResponse<?>> buildErrorResponseEntity(ApiError apiError1) {
        return ResponseEntity
                .status(apiError1.getStatus())
                .body(new ApiResponse<>(apiError1));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerError(Exception exception){
        ApiError apiError1 = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(exception.getMessage())
                .build();

        return buildErrorResponseEntity(apiError1);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerError(MethodArgumentNotValidException exception){
        List<String> errors = exception
                .getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.toList());

        ApiError apiError1 = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .message("Input Validator failed")
                .subErrors(errors)
                .build();

        return buildErrorResponseEntity(apiError1);
    }
}
