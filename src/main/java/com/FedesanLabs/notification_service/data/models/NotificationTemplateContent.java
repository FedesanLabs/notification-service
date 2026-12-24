package com.FedesanLabs.notification_service.data.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(
        name = "notification_templates"
)
@Getter
public class NotificationTemplateContent {
    @OneToMany(
            mappedBy = "template",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<TemplateContent> contents = new ArrayList<>();
    private String name;
    @Id
    private UUID id = UUID.randomUUID();
}
