/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.ExceptionHandler;

import com.cdac.test.DTO.ApiResponse;
import java.io.IOException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

/**
 *
 * @author hcdc
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> ResourceNotFoundExceptionHandler(ResourceNotFoundException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(e.getMessage()));

    }

    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<?> AlreadyExistExceptionHandler(AlreadyExistException e) {

        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse(e.getMessage()));

    }

    @ExceptionHandler(ForbiddenUser.class)
    public ResponseEntity<?> ForbiddenUserHandler(ForbiddenUser e) {

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiResponse(e.getMessage()));

    }
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<?> handleMaxSizeException(MaxUploadSizeExceededException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Maximum allowed size is 10 MB."));
    }

    @ExceptionHandler(IOException.class)
    public ResponseEntity<?> IOExceptionHandler(IOException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("File handling error: " + e.getMessage()));
    }
}
