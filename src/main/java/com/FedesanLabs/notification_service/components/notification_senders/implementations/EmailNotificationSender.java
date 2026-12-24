package com.FedesanLabs.notification_service.components.notification_senders.implementations;

import com.FedesanLabs.notification_service.clients.SMTPClient;
import com.FedesanLabs.notification_service.components.notification_senders.interfaces.NotificationSender;
import com.FedesanLabs.notification_service.components.template_renders.dtos.EmailTemplateContent;
import com.FedesanLabs.notification_service.components.template_renders.services.EmailContentRendererService;
import com.FedesanLabs.notification_service.data.models.TemplateContent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@AllArgsConstructor
public class EmailNotificationSender implements NotificationSender {

    private final EmailContentRendererService emailContentRendererService;
    private final SMTPClient smtpClient;

    @Override
    public void notify(String recipient, TemplateContent templateContent, Map<String, Object> parameters) {
        EmailTemplateContent content = getNotificationTemplateContentAndReplaceParameters(templateContent, parameters);
        smtpClient.sendEmail(
                content.subject(),
                content.body(),
                recipient
        );
    }

    private EmailTemplateContent getNotificationTemplateContentAndReplaceParameters(TemplateContent templateContent, Map<String, Object> parameters) {
        return emailContentRendererService.render(templateContent, parameters);
    }
}
