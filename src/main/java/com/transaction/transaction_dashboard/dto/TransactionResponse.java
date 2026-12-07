package com.transaction.transaction_dashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long transactionId,
        String transactionName,
        String transactionDescription,
        BigDecimal transactionAmount,
        String transactionType,
        LocalDateTime transactionDate
) {

}