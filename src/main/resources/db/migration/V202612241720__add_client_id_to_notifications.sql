ALTER TABLE notifications
    ADD COLUMN client_id VARCHAR(255) NOT NULL,
    DROP INDEX uk_notification_idempotency_key,
    ADD CONSTRAINT uk_notification_client_idempotency
        UNIQUE (client_id, idempotency_key);