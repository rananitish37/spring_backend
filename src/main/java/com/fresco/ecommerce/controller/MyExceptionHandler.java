package com.fresco.ecommerce.controller;

import com.fresco.ecommerce.errorBean.CustomException;
import com.fresco.ecommerce.errorBean.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class MyExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException e){
        ErrorResponse errorResponse = new ErrorResponse(e.getMsg(),e.getHttpStatus());
        return new ResponseEntity<>(errorResponse,errorResponse.getHttpStatus());
    }

}