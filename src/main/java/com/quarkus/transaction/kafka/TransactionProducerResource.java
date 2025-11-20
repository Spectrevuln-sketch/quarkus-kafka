package com.quarkus.transaction.kafka;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionProducerResource {

    @Inject
    @Channel("transactions-producer")
    Emitter<TransactionMessage> emitter;

    @POST
    public String send(TransactionMessage msg) {
        if (msg.getTransactionId() == null) {
            msg.setTransactionId("TXN-" + System.currentTimeMillis());
        }
        emitter.send(msg);
        return "sent:" + msg.getTransactionId();
    }
}