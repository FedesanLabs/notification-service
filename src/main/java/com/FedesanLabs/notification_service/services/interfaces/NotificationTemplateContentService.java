package com.FedesanLabs.notification_service.services.interfaces;

import com.FedesanLabs.notification_service.data.enums.NotificationChannel;
import com.FedesanLabs.notification_service.data.models.TemplateContent;

public interface NotificationTemplateContentService {
    TemplateContent findByChannelAndTemplateName(NotificationChannel channel, String name);
}
