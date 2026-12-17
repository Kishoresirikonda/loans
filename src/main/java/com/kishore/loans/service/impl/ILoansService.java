package com.kishore.loans.service.impl;

import com.kishore.loans.constants.LoansConstants;
import com.kishore.loans.dto.LoansDto;
import com.kishore.loans.entity.Loans;
import com.kishore.loans.exceptions.LoanAlreadyExistsException;
import com.kishore.loans.exceptions.ResourceNotFoundException;
import com.kishore.loans.mappers.LoansMapper;
import com.kishore.loans.repository.LoansRepository;
import com.kishore.loans.service.LoansService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class ILoansService implements LoansService {
    private LoansRepository loansRepository;

    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> loans = loansRepository.findByMobileNumber(mobileNumber);
        if(loans.isPresent()){
            throw new LoanAlreadyExistsException("Loan with Mobile Number Already Exists:"+mobileNumber);
        }

        loansRepository.save(createNewLoan(mobileNumber));
    }

    @Override
    public LoansDto findLoan(String mobileNumber) {
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()->new ResourceNotFoundException("Loan","Mobile Number",mobileNumber)
        );

        return LoansMapper.loansToLoansDtoMapper(loans,new LoansDto());
    }

    @Override
    public boolean updateLoan(LoansDto loansDto) {
        Loans loans = loansRepository.findByLoanNumber(loansDto.getLoanNumber()).orElseThrow(
                ()->new ResourceNotFoundException("Loan","LoanNumber",loansDto.getLoanNumber())
        );
        loans.setMobileNumber(loansDto.getMobileNumber());
        loans.setLoanType(loansDto.getLoanType());
        loans.setTotalLoan(loansDto.getTotalLoan());
        loans.setAmountPaid(loansDto.getAmountPaid());
        loans.setOutstandingAmount(loansDto.getOutstandingAmount());
        loans.setUpdatedAt(LocalDateTime.now());
        loans.setUpdatedBy("LOANS_MS");
        loansRepository.save(loans);
        return true;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()->new ResourceNotFoundException("Loans","mobileNumber",mobileNumber)
        );

        Long loanId = loans.getLoanId();
        loansRepository.deleteById(loanId);

        return true;
    }

    private Loans createNewLoan(String mobileNumber) {
        Loans newLoan = new Loans();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(randomLoanNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setCreatedAt(LocalDateTime.now());
        newLoan.setCreatedBy("LOANS_MS");
        return newLoan;
    }
}
