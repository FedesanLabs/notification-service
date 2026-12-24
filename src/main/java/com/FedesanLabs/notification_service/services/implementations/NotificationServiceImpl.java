package com.FedesanLabs.notification_service.services.implementations;

import com.FedesanLabs.notification_service.components.notification_senders.interfaces.NotificationSender;
import com.FedesanLabs.notification_service.controllers.request.SendNotificationRequest;
import com.FedesanLabs.notification_service.data.enums.NotificationStatus;
import com.FedesanLabs.notification_service.data.models.Notification;
import com.FedesanLabs.notification_service.data.models.TemplateContent;
import com.FedesanLabs.notification_service.data.repositories.NotificationRepository;
import com.FedesanLabs.notification_service.services.interfaces.NotificationService;
import com.FedesanLabs.notification_service.services.interfaces.NotificationTemplateContentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

@Service
@AllArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationTemplateContentService notificationTemplateContentService;
    private final NotificationSender notificationSender;
    private final NotificationRepository notificationRepository;
    private final TransactionTemplate transactionTemplate;

    @Override
    public void sendNotification(SendNotificationRequest request, String clientId) {
        Notification notification = createNotification(request, clientId);
        NotificationStatus result;

        try {
            notificationSender.notify(request.recipient(), getNotificationTemplateContent(request), request.parameters());
            result = NotificationStatus.SENT;
        } catch (Exception e) {
            log.error("Error sending notification {} to {}", request.template(), request.recipient());
            result = NotificationStatus.FAILED;
        }

        NotificationStatus finalStatus = result;
        transactionTemplate.executeWithoutResult(status -> {
            Notification entity = notificationRepository
                    .findById(notification.getId())
                    .orElseThrow();

            entity.changeStatus(finalStatus);
        });
    }

    private Notification createNotification(SendNotificationRequest request, String clientId) {
        return transactionTemplate.execute(_ -> {
            Notification notification = new Notification(request.channel(), request.idempotencyKey(), request.recipient(), clientId);
            notification.changeStatus(NotificationStatus.PENDING);
            return notificationRepository.save(notification);
        });
    }

    private TemplateContent getNotificationTemplateContent(SendNotificationRequest request) {
        return notificationTemplateContentService.findByChannelAndTemplateName(request.channel(), request.template());
    }
}
