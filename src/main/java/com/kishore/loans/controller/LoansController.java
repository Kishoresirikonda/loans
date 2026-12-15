package com.kishore.loans.controller;

import com.kishore.loans.constants.LoansConstants;
import com.kishore.loans.dto.LoansDto;
import com.kishore.loans.dto.ResponseDto;
import com.kishore.loans.service.LoansService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.geom.RectangularShape;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class LoansController {

    private LoansService loansService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createLoan(@RequestParam String mobileNumber){
        loansService.createLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(HttpStatus.CREATED.toString(),LoansConstants.MESSAGE_201));
    }

}
