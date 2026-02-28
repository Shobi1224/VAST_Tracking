package com.example.vast_service.service;



import com.example.vast_service.util.VastTemplateBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.UUID;

@Service
public class VastService {

    private final VastTemplateBuilder templateBuilder;

    public VastService(VastTemplateBuilder templateBuilder) {
        this.templateBuilder = templateBuilder;
    }

    public String generateVast(String campaignId, String deviceId) throws IOException {

        String impId = UUID.randomUUID().toString();

        return templateBuilder.buildVastXml(impId, campaignId, deviceId);
    }
}
