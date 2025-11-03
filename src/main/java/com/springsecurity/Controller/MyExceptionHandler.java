package com.springsecurity.Controller;

import com.springsecurity.ErrorBean.CustomException;
import com.springsecurity.ErrorBean.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {
//

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException e)
    {
        ErrorResponse errorResponse = new ErrorResponse(e.getHttpStatus(), e.getMsg());
//        return new ResponseEntity<>(errorResponse,errorResponse.getStatus());
        return ResponseEntity.ok(errorResponse);
    }





}
