package com.FedesanLabs.notification_service.controllers.request;

import com.FedesanLabs.notification_service.data.enums.NotificationChannel;

import java.util.Map;

public record SendNotificationRequest(
        NotificationChannel channel,
        String template,
        String recipient,
        String idempotencyKey,
        Map<String, Object> parameters
) {
}
