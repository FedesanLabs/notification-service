package com.FedesanLabs.notification_service.data.models;

import com.FedesanLabs.notification_service.data.enums.NotificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
public class NotificationStatusHistory {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "notification_id", nullable = false)
    private Notification notification;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationStatus status;
    private LocalDateTime finishedAt = null;
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    @Id
    private UUID id = UUID.randomUUID();

    public NotificationStatusHistory(Notification notification, NotificationStatus status) {
        this.notification = notification;
        this.status = status;
    }

    public boolean isCurrent() {
        return this.finishedAt == null;
    }

    public void finishStatus() {
        this.finishedAt = LocalDateTime.now();
    }
}
