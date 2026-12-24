package com.FedesanLabs.notification_service.components.notification_senders.interfaces;

import com.FedesanLabs.notification_service.data.models.TemplateContent;

import java.util.Map;

public interface NotificationSender {
    void notify(String recipient, TemplateContent templateContent, Map<String, Object> parameters);
}
