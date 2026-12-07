package com.transaction.transaction_dashboard.entity;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.transaction.transaction_dashboard.ApplicationConstants.*;
import jakarta.persistence.*;



@Entity 
public class Transaction{
    @Id
    String transactionId;
    @ManyToOne 
    private Account account ;
    String transactionName;
    String transactionDescription;
    BigDecimal transactionAmount;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    LocalDateTime transactionDate;
}