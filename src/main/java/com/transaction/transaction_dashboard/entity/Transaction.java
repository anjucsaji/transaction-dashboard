package com.transaction.transaction_dashboard.entity;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.transaction.transaction_dashboard.ApplicationConstants.*;
import jakarta.persistence.*;



@Entity 
public class Transaction{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long transactionId;
    @ManyToOne 
    private Account account ;
    String transactionName;
    String transactionDescription;
    BigDecimal transactionAmount;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    
    LocalDateTime transactionDate;

    public Long getTransactionId(){
        return transactionId;
    }
    public String getTransactionName(){
        return transactionName;
    }
    public String getDescription(){
        return transactionDescription;
    }
    public BigDecimal getAmount(){
        return transactionAmount;
    }
    public String getType(){
        return transactionType.name();
    }
    public LocalDateTime getTransactionDate(){
        return transactionDate;
    }

    @PrePersist 
   protected void setTransactionDate(){
    transactionDate=LocalDateTime.now();
   }

    public void setTransactionName(String transactionName){
    this.transactionName =transactionName;
   }

    public void setTransactionDescription(String transactionDescription){
    this.transactionDescription =transactionDescription;
   }


     public void setTransactionAmount(BigDecimal transactionAmount){
    this.transactionAmount =transactionAmount;
   }

     public void setTransactionType(TransactionType transactionType){
    this.transactionType =transactionType;
   }

     public void setAccount(Account account){
    this.account =account;
   }
}