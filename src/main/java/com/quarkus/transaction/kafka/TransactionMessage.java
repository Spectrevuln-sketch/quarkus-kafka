package com.quarkus.transaction.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionMessage {
    private String transactionId;    
    private String accountId;        
    private String type;             
    private double amount;           
    private String currency;         
    private long timestamp;
}
