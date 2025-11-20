package com.quarkus.transaction.kafka;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import com.quarkus.transaction.TransactionService;
import com.quarkus.transaction.entity.TransactionEntity;

@ApplicationScoped
public class TransactionConsumer {

    @Inject
    TransactionService service;

    @Inject
    @Channel("transactions-out")
    Emitter<TransactionEntity> outEmitter;

    // incoming binding "transactions-in" receives TransactionMessage (Jackson deserialized)
    @Incoming("transactions-in")
    public void consume(TransactionMessage msg) {
        TransactionEntity processed = service.process(msg);

        // publish processed entity to out topic
        outEmitter.send(processed);
    }
}
