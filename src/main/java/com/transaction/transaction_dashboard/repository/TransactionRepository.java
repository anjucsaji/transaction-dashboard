package com.transaction.transaction_dashboard.repository;

import com.transaction.transaction_dashboard.entity.*;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface TransactionRepository extends JpaRepository<Transaction, String> {

 List<Transaction> findByAccount_AccountId(String accountId);
 
}