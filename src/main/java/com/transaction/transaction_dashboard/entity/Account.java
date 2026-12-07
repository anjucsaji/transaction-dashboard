package com.transaction.transaction_dashboard.entity;

import jakarta.persistence.*;

@Entity 
public class Account {
    @Id
    String accountId;
    String accountFirstName;
    String accountLastName;
    String accountNumber;
    String emailID;
    String accountType;
    String accountStatus;
    String phoneNumber;
    String address;

    public String getAccountId() {
        return accountId;
    }
}

