package com.quarkus.transaction.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity extends PanacheEntity {
    @Column(unique = true)
    public String transactionId;

    public String accountId;
    public String type;
    public double amount;
    public String currency;
    public long timestamp;

    public double fee;
    public double netAmount;
    public String status; 
    public String statusDescription;
}
