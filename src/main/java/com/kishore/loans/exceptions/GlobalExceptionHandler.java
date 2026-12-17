package com.kishore.loans.exceptions;

import com.kishore.loans.constants.LoansConstants;
import com.kishore.loans.controller.LoansController;
import com.kishore.loans.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(LoanAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> loanAlreadyExistsExceptionHandler(LoanAlreadyExistsException loanAlreadyExistsException, WebRequest webRequest){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(
                        webRequest.getDescription(false),
                        HttpStatus.BAD_REQUEST.toString(),
                        loanAlreadyExistsException.getMessage(),
                        LocalDateTime.now()
                ));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> resourceNotFoundExceptionHandler(ResourceNotFoundException resourceNotFoundException,WebRequest webRequest){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponseDto(
                        webRequest.getDescription(false),
                        HttpStatus.NOT_FOUND.toString(),
                        resourceNotFoundException.getMessage(),
                        LocalDateTime.now()
                ));
    }
}
