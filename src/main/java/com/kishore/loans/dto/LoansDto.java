package com.kishore.loans.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@JsonPropertyOrder({ "mobileNumber", "loanNumber", "loanType", "totalLoan", "amountPaid", "outstandingAmount" })
public class LoansDto {
    @NotEmpty(message = "Mobile number should not be Empty Or null")
    @Pattern(regexp = "^[0-9]{10}$",message = "Mobile number should contains only digits and length 10")
    private String mobileNumber;

    @NotEmpty(message = "loan number should not be empty or null")
    @Pattern(regexp = "^[0-9]{12}$",message = "LoanNumber must be 12 digits")
    private String loanNumber;

    @NotEmpty(message = "LoanType can not be a null or empty")
    private String loanType;

    @Positive(message = "Total loan amount should be greater than zero")
    private int totalLoan;

    @PositiveOrZero(message = "Total loan amount paid should be equal or greater than zero")
    private int amountPaid;

    @PositiveOrZero(message = "Total outstanding amount should be equal or greater than zero")
    private int outstandingAmount;
}
