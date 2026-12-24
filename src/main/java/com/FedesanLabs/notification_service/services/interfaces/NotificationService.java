package com.FedesanLabs.notification_service.services.interfaces;

import com.FedesanLabs.notification_service.controllers.request.SendNotificationRequest;

public interface NotificationService {
    void sendNotification(SendNotificationRequest request, String clientId);
}
