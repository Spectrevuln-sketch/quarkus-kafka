package com.quarkus.transaction.kafka;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;

import org.eclipse.microprofile.reactive.messaging.Emitter;

import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import com.quarkus.transaction.entity.TransactionEntity;
import com.quarkus.transaction.kafka.TransactionMessage;
import com.quarkus.transaction.TransactionService;

public class TransactionConsumerTest {

    @Test
    public void testConsume_sendsProcessedEntity() throws Exception {
        // Arrange
        TransactionMessage msg = new TransactionMessage(
            "tx-123", "acct-1", "DEBIT", 100.0, "USD", 0L
        );

        TransactionEntity expected = new TransactionEntity();
        expected.transactionId = "tx-123";
        expected.accountId = "acct-1";
        expected.type = "DEBIT";
        expected.amount = 100.0;
        expected.currency = "USD";
        expected.timestamp = System.currentTimeMillis();

        // Fake service that returns our expected entity (skip persistence logic)
        TransactionService fakeService = new TransactionService() {
            @Override
            public TransactionEntity process(TransactionMessage m) {
                return expected;
            }
        };

        TransactionConsumer consumer = new TransactionConsumer();
        consumer.service = fakeService;

        @SuppressWarnings("unchecked")
        Emitter<TransactionEntity> emitter = Mockito.mock(Emitter.class);
        Mockito.when(emitter.send(Mockito.any(TransactionEntity.class)))
               .thenReturn(CompletableFuture.completedFuture(null));

        consumer.outEmitter = emitter;

        // Act
        consumer.consume(msg);

        // Assert
        ArgumentCaptor<TransactionEntity> captor = ArgumentCaptor.forClass(TransactionEntity.class);
        Mockito.verify(emitter).send(captor.capture());
        TransactionEntity sent = captor.getValue();

        assertNotNull(sent, "Emitter should have received a TransactionEntity");
        assertEquals(expected.transactionId, sent.transactionId);
        assertEquals(expected.accountId, sent.accountId);
        assertEquals(expected.type, sent.type);
        assertEquals(expected.amount, sent.amount, 0.001);
        assertEquals(expected.currency, sent.currency);
    }
}
