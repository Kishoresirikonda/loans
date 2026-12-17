package com.kishore.loans.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({ "mobileNumber", "loanNumber", "loanType", "totalLoan", "amountPaid", "outstandingAmount" })
public class LoansDto {
    private String mobileNumber;

    private String loanNumber;

    private String loanType;

    private int totalLoan;

    private int amountPaid;

    private int outstandingAmount;
}
