package com.FedesanLabs.notification_service.data.repositories;

import com.FedesanLabs.notification_service.data.enums.NotificationChannel;
import com.FedesanLabs.notification_service.data.models.TemplateContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface NotificationTemplateContentRepository extends JpaRepository<TemplateContent, UUID> {
    Optional<TemplateContent> findByChannelAndTemplate_name(NotificationChannel channel, String name);
}
