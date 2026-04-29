package com.ms.user.service.exceptions;

import com.ms.user.service.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(ResourceNotFoundExceptions.class)
    public ResponseEntity<ApiResponse> handlerResourceNotFoundException(ResourceNotFoundExceptions ex){
            String message = ex.getMessage();
            ApiResponse response = new ApiResponse();
            response.setMessage(message);
            response.setSuccess(true);
            response.setStatus(HttpStatus.NOT_FOUND);

            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

    }
}
