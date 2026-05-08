package br.com.zenon;

import java.math.BigDecimal;

public record Transactional(
        int step,
        TransactionType type,
        BigDecimal amount,
        TransactionCustomer origin,
        TransactionCustomer recipient,
        boolean isFraud,
        boolean isFlaggedFraud
        ){ }
