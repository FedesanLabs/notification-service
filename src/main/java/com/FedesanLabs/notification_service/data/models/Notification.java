package com.FedesanLabs.notification_service.data.models;

import com.FedesanLabs.notification_service.data.enums.NotificationChannel;
import com.FedesanLabs.notification_service.data.enums.NotificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.FedesanLabs.notification_service.data.enums.NotificationStatus.CREATED;

@Entity
@Table(
        name = "notifications",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_notification_client_idempotency",
                        columnNames = {"client_id", "idempotency_key"}
                )
        }
)
@NoArgsConstructor
@Getter
public class Notification {

    @Enumerated(EnumType.STRING)
    private NotificationChannel channel;
    @Column(nullable = false)
    private String idempotencyKey;
    @Column(nullable = false)
    private String recipient;
    @Column(name = "client_id", nullable = false, updatable = false)
    private String clientId;
    @OneToMany(
            mappedBy = "notification",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<NotificationStatusHistory> statuses;
    @Id
    private UUID id = UUID.randomUUID();

    public Notification(NotificationChannel channel, String idempotencyKey, String recipient, String clientId) {
        this.channel = channel;
        this.idempotencyKey = idempotencyKey;
        this.recipient = recipient;
        this.clientId = clientId;
        this.statuses = new ArrayList<>(List.of(
                new NotificationStatusHistory(this, CREATED)
        ));
    }

    public void changeStatus(NotificationStatus status) {
        statuses.stream()
                .filter(NotificationStatusHistory::isCurrent)
                .findFirst()
                .ifPresent(NotificationStatusHistory::finishStatus);

        statuses.add(new NotificationStatusHistory(this, status));
    }
}
