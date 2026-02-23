package com.bank.service.impl;

import org.springframework.stereotype.Service;

@Service
public class BankService {

    public Double getBalance(String userId) {
        // DB / Repository call
        return 25430.75;
    }

    public String getLastTransactions(String userId) {
        return "₹2000 debit, ₹5000 credit, ₹1200 debit";
    }

    public boolean checkLoanEligibility(String userId) {
        return true;
    }
}
