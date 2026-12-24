package com.FedesanLabs.notification_service.data.models;

import com.FedesanLabs.notification_service.data.enums.NotificationChannel;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.UUID;

@Entity
@Table(
        name = "template_contents"
)
@Getter
public class TemplateContent {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "template_id", nullable = false)
    private NotificationTemplateContent template;
    @Column(nullable = false)
    private String subject;
    @Column(nullable = false)
    private String body;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationChannel channel;
    @Id
    private UUID id = UUID.randomUUID();
}
