package com.transaction.transaction_dashboard.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import com.transaction.transaction_dashboard.ApplicationConstants.TransactionType;

public record CreateTransactionRequest(
        @NotBlank @Size(max = 100) String transactionName,
        @Size(max = 250) String transactionDescription,
        @NotNull @Positive BigDecimal transactionAmount,
        @NotNull TransactionType transactionType
) {}