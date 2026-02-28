package com.example.vast_service.util;



import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

@Component
public class VastTemplateBuilder {

    public String buildVastXml(String impId, String campaignId, String deviceId) throws IOException {

        ClassPathResource resource = new ClassPathResource("templates/vast-template.xml");

        String template;
        try (Scanner scanner = new Scanner(resource.getInputStream(), StandardCharsets.UTF_8)) {
            template = scanner.useDelimiter("\\A").next();
        }

        return template
                .replace("{{IMPID}}", impId)
                .replace("{{CID}}", campaignId)
                .replace("{{DEVICE}}", deviceId);
    }
}
