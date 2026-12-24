DROP TABLE notification_statuses;

CREATE TABLE notification_status_history (
    id BINARY(16) NOT NULL,
    notification_id BINARY(16) NOT NULL,
    status VARCHAR(255) NOT NULL,
    finished_at DATETIME(6) NULL,
    created_at DATETIME(6) NOT NULL,

    CONSTRAINT pk_notification_status_history
        PRIMARY KEY (id),

    CONSTRAINT fk_notification_status_history_notification
        FOREIGN KEY (notification_id)
        REFERENCES notifications (id)
);

CREATE INDEX idx_notification_status_history_current
    ON notification_status_history (notification_id, finished_at);