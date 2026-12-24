package com.FedesanLabs.notification_service.components.template_renders.services;

import com.FedesanLabs.notification_service.components.template_renders.dtos.EmailTemplateContent;
import com.FedesanLabs.notification_service.components.template_renders.implementations.MustacheTemplateRenderer;
import com.FedesanLabs.notification_service.data.models.TemplateContent;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class EmailContentRendererService {
    private final MustacheTemplateRenderer templateRenderer;

    public EmailTemplateContent render(
            TemplateContent content,
            Map<String, Object> parameters
    ) {
        return new EmailTemplateContent(
                templateRenderer.render(content.getSubject(), parameters),
                templateRenderer.render(content.getBody(), parameters)
        );
    }
}
