package com.quarkus.transaction.repo;

import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import com.quarkus.transaction.entity.TransactionEntity;

@ApplicationScoped
public class TransactionRepository implements PanacheRepository<TransactionEntity> {
}