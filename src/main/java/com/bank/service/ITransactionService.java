package com.bank.service;

import java.util.List;

import com.bank.entity.Transaction;

public interface ITransactionService {
    Transaction addTransaction(Transaction transaction);
    Transaction getTransaction(long id);
    List<Transaction> getAllTransactions(long accountNumber);
}

