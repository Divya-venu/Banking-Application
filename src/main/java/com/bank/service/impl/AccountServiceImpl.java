package com.bank.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.Transaction;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import com.bank.service.IAccountService;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository txnRepo;

    @Override
    public Account createAccount(Account account) {
        return accountRepo.save(account);
    }

    @Override
    public double checkBalance(long accNo) {
        Account acc = accountRepo.findById(accNo)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found: " + accNo));
        return acc.getBalance();
    }

    @Override
    public Account deposit(long accNo, double amount) {
        Account acc = accountRepo.findById(accNo)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found: " + accNo));

        acc.setBalance(acc.getBalance() + amount);
        accountRepo.save(acc);

        txnRepo.save(new Transaction(
                null, "CREDIT", amount, LocalDateTime.now(), accNo));

        return acc;
    }

    @Override
    public Account withdraw(long accNo, double amount) {
        Account acc = accountRepo.findById(accNo)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found: " + accNo));

        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        accountRepo.save(acc);

        txnRepo.save(new Transaction(
                null, "DEBIT", amount, LocalDateTime.now(), accNo));

        return acc;
    }

    @Override
    public boolean transfer(long fromAcc, long toAcc, double amount) {

        withdraw(fromAcc, amount);   // will throw exception if fails
        deposit(toAcc, amount);

        return true;
    }
}
