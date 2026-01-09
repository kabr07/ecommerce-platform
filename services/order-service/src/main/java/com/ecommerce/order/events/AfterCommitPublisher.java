package com.ecommerce.order.events;

import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * Запускает действие строго ПОСЛЕ успешного коммита транзакции.
 */
@Component
public class AfterCommitPublisher {

    public void run(Runnable action) {
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            // если транзакции нет — выполняем сразу
            action.run();
            return;
        }

        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                action.run();
            }
        });
    }
}
