package com.FedesanLabs.notification_service.services.implementations;

import com.FedesanLabs.notification_service.data.enums.NotificationChannel;
import com.FedesanLabs.notification_service.data.models.TemplateContent;
import com.FedesanLabs.notification_service.data.repositories.NotificationTemplateContentRepository;
import com.FedesanLabs.notification_service.services.interfaces.NotificationTemplateContentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@AllArgsConstructor
@Service
public class NotificationTemplateContentServiceImpl implements NotificationTemplateContentService {

    private final NotificationTemplateContentRepository notificationTemplateContentRepository;

    @Override
    public TemplateContent findByChannelAndTemplateName(NotificationChannel channel, String name) {
        return notificationTemplateContentRepository
                .findByChannelAndTemplate_name(channel, name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Template not found"));
    }
}
