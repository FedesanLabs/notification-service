package com.FedesanLabs.notification_service.data.repositories;

import com.FedesanLabs.notification_service.data.models.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {
}
