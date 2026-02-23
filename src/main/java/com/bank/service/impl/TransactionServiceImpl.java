package com.bank.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Transaction;
import com.bank.repository.TransactionRepository;
import com.bank.service.ITransactionService;

@Service
public class TransactionServiceImpl implements ITransactionService {

    @Autowired
    private TransactionRepository repo;

    public Transaction addTransaction(Transaction transaction) {
        return repo.save(transaction);
    }

    public Transaction getTransaction(long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Transaction> getAllTransactions(long accNo) {
        return repo.findByAccountNumber(accNo);
    }
}
