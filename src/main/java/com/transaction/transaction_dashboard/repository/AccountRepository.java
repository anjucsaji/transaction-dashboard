package com.transaction.transaction_dashboard.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


import com.transaction.transaction_dashboard.entity.Account;

@Repository 
public interface AccountRepository extends JpaRepository<Account,String> {
    
}
