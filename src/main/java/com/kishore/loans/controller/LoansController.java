package com.kishore.loans.controller;

import com.kishore.loans.constants.LoansConstants;
import com.kishore.loans.dto.LoansDto;
import com.kishore.loans.dto.ResponseDto;
import com.kishore.loans.entity.BaseEntity;
import com.kishore.loans.entity.Loans;
import com.kishore.loans.service.LoansService;
import jakarta.persistence.EntityListeners;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.awt.geom.RectangularShape;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Validated
public class LoansController {

    private LoansService loansService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createLoan(
            @Pattern(regexp="(^[0-9]{10}$)",message = "Mobile Number must be 10 digits")
            @RequestParam String mobileNumber){
        loansService.createLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(HttpStatus.CREATED.toString(),LoansConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<LoansDto> fetchLoan(
            @Pattern(regexp="(^[0-9]{10}$)",message = "Mobile Number must be 10 digits")
            @RequestParam String mobileNumber){
        LoansDto loansDto = loansService.findLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK)
                .body(loansDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateLoan(@Valid @RequestBody LoansDto loansDto){
        boolean update = loansService.updateLoan(loansDto);
        if(update){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(HttpStatus.OK.toString(),LoansConstants.MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(HttpStatus.INTERNAL_SERVER_ERROR.toString(),LoansConstants.MESSAGE_417_UPDATE));
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteLoan(
            @Pattern(regexp="(^[0-9]{10}$)",message = "Mobile Number must be 10 digits")
            @RequestParam String mobileNumber){
        boolean isDeleted = loansService.deleteAccount(mobileNumber);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(HttpStatus.OK.toString(),LoansConstants.MESSAGE_200));
        }
        else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(LoansConstants.STATUS_417, LoansConstants.MESSAGE_417_DELETE));
        }
    }

}
