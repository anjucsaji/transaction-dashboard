package com.transaction.transaction_dashboard.service;

import com.transaction.transaction_dashboard.entity.*;
import com.transaction.transaction_dashboard.repository.*;
import com.transaction.transaction_dashboard.dto.*;
import java.util.*;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service 
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository , AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository=accountRepository;
    }
    
  public  List<TransactionResponse> getTransactionByAccountId(String accountId) {
        return transactionRepository.findByAccount_AccountId(accountId).stream()
        .map(transaction -> new TransactionResponse(transaction.getTransactionId(),
        transaction.getTransactionName(),
    transaction.getDescription(),
transaction.getAmount(),transaction.getType(),
transaction.getTransactionDate())).toList();
    }

    public void createTransaction (String accountid , CreateTransactionRequest request){

        Account account = accountRepository.findById(accountid).orElseThrow(() -> new IllegalArgumentException("Account Not Found"));
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
          transaction.setAccount(account);
    transaction.setTransactionName(request.transactionName());
    transaction.setTransactionDescription(request.transactionDescription());
    transaction.setTransactionAmount(request.transactionAmount());
    transaction.setTransactionType(request.transactionType());

    transactionRepository.save(transaction);

    }

}
