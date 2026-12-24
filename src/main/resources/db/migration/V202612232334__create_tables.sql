CREATE TABLE notification_templates (
    id BINARY(16) PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE template_contents (
    id BINARY(16) PRIMARY KEY,
    template_id BINARY(16) NOT NULL,
    subject VARCHAR(255) NOT NULL,
    body TEXT NOT NULL,

    CONSTRAINT fk_template_content_template
        FOREIGN KEY (template_id)
        REFERENCES notification_templates (id)
);

CREATE TABLE notifications (
    id BINARY(16) PRIMARY KEY,
    channel VARCHAR(255) NOT NULL,
    idempotency_key VARCHAR(255) NOT NULL,
    recipient VARCHAR(255) NOT NULL,

    CONSTRAINT uk_notification_idempotency_key
        UNIQUE (idempotency_key)
);

CREATE TABLE notification_statuses (
    notification_id BINARY(16) NOT NULL,
    position INTEGER NOT NULL,
    status VARCHAR(255) NOT NULL,

    CONSTRAINT pk_notification_statuses
        PRIMARY KEY (notification_id, position),

    CONSTRAINT fk_notification_status_notification
        FOREIGN KEY (notification_id)
        REFERENCES notifications (id)
);

CREATE INDEX idx_template_contents_template_id
    ON template_contents (template_id);