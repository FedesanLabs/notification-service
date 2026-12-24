package com.FedesanLabs.notification_service.controllers.interfaces;

import com.FedesanLabs.notification_service.controllers.request.SendNotificationRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@RequestMapping("/notifications")
public interface NotificationController {

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/send")
    void sendNotification(@Validated @RequestBody SendNotificationRequest request);

}
