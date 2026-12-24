package com.FedesanLabs.notification_service.components.template_renders.interfaces;

import java.util.Map;

public interface TemplateRender {
    String render(String template, Map<String, Object> parameters);
}
