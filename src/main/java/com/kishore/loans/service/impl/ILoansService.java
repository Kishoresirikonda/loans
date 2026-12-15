package com.kishore.loans.service.impl;

import com.kishore.loans.dto.LoansDto;
import com.kishore.loans.entity.Loans;
import com.kishore.loans.mappers.LoansMapper;
import com.kishore.loans.repository.LoansRepository;
import com.kishore.loans.service.LoansService;
import lombok.AllArgsConstructor;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class ILoansService implements LoansService {
    private LoansRepository loansRepository;
    @Override
    public void createLoan(LoansDto loansDto) {
        Loans loans = LoansMapper.loansDtoToLoansMapper(loansDto,new Loans());
        loans.setCreatedAt(LocalDateTime.now());
        loans.setCreatedBy("LOANS_MS");
        loansRepository.save(loans);
    }
}
