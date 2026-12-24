package com.FedesanLabs.notification_service.controllers.implementations;

import com.FedesanLabs.notification_service.controllers.interfaces.NotificationController;
import com.FedesanLabs.notification_service.controllers.request.SendNotificationRequest;
import com.FedesanLabs.notification_service.services.interfaces.NotificationService;
import lombok.AllArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class NotificationControllerImpl implements NotificationController {

    private final NotificationService notificationService;

    @Override
    public void sendNotification(SendNotificationRequest request, Jwt jwt) {
        notificationService.sendNotification(request, jwt.getSubject());
    }
}
