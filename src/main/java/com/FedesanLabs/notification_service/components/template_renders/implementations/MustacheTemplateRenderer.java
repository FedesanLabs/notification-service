package com.FedesanLabs.notification_service.components.template_renders.implementations;

import com.FedesanLabs.notification_service.components.template_renders.interfaces.TemplateRender;
import com.samskivert.mustache.Mustache;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@AllArgsConstructor
public class MustacheTemplateRenderer implements TemplateRender {

    private final Mustache.Compiler compiler;

    @Override
    public String render(String template, Map<String, Object> parameters) {
        return compiler
                .compile(template)
                .execute(parameters);
    }
}
