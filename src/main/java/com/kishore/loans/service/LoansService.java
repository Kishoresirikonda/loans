package com.kishore.loans.service;

import com.kishore.loans.dto.LoansDto;
import com.kishore.loans.entity.Loans;

public interface LoansService {
    void createLoan(String mobileNumber);

    LoansDto findLoan(String mobileNumber);

    boolean updateLoan(LoansDto loansDto);

    boolean deleteAccount(String mobileNumber);
}
