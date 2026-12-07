package com.transaction.transaction_dashboard.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.transaction.transaction_dashboard.service.*;

import jakarta.validation.Valid;

import com.transaction.transaction_dashboard.dto.*;

import java.util.*;

@RestController 
@RequestMapping ("/accounts") 
public class TransactionController {
 
    private final TransactionService transactionService;

 public   TransactionController(TransactionService transactionService){
    this.transactionService = transactionService;}

 @GetMapping ("/transaction")
 public  List<TransactionResponse> getTransaction(@RequestParam String accountId){
    return transactionService.getTransactionByAccountId(accountId);
 }

 @PostMapping ("/transaction")
 public ResponseEntity<String> createTransaction(@RequestParam String accountId, @Valid @RequestBody CreateTransactionRequest request){
   transactionService.createTransaction(accountId,request);

   return ResponseEntity.status(201).body("Transaction created successfully");

 }


}