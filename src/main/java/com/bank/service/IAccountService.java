package com.bank.service;

import com.bank.entity.Account;

public interface IAccountService {
    Account createAccount(Account account);
    double checkBalance(long accountNumber);
    Account deposit(long accountNumber, double amount);
    Account withdraw(long accountNumber, double amount);
    boolean transfer(long fromAcc, long toAcc, double amount);
}

