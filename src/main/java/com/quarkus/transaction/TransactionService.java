package com.quarkus.transaction;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import com.quarkus.transaction.kafka.TransactionMessage;
import com.quarkus.transaction.repo.TransactionRepository;
import com.quarkus.transaction.entity.TransactionEntity;

import java.time.Instant;

@ApplicationScoped
public class TransactionService {

    @Inject
    TransactionRepository repo;

    // Simple business rules:
    // - fee = amount * 0.005 for DEBIT, 0.002 for CREDIT
    // - netAmount = amount - fee (for debit) or amount + fee (for credit)
    // - statusDescription derived
    public TransactionEntity process(TransactionMessage msg) {
        TransactionEntity e = new TransactionEntity();
        e.transactionId = msg.getTransactionId();
        e.accountId = msg.getAccountId();
        e.type = msg.getType();
        e.amount = msg.getAmount();
        e.currency = msg.getCurrency();
        e.timestamp = msg.getTimestamp() > 0 ? msg.getTimestamp() : Instant.now().toEpochMilli();

        double fee = 0.0;
        if ("DEBIT".equalsIgnoreCase(e.type)) {
            fee = e.amount * 0.005;
            e.netAmount = e.amount - fee;
            e.statusDescription = "Debited with fee";
        } else {
            fee = e.amount * 0.002;
            e.netAmount = e.amount + fee;
            e.statusDescription = "Credited with fee";
        }
        e.fee = Math.round(fee * 100.0) / 100.0;
        e.status = "PROCESSED";

        repo.persist(e);
        return e;
    }
}