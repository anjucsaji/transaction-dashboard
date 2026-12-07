package com.transaction.transaction_dashboard.service;

import com.transaction.transaction_dashboard.entity.*;
import com.transaction.transaction_dashboard.repository.*;
import java.util.*;

import org.springframework.stereotype.Service;

@Service 
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    
  public  List<Transaction> getTransactionByAccountId(String accountId) {
        return transactionRepository.findByAccount_AccountId(accountId);
    }

}
