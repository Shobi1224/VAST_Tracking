package com.example.vast_service.controller;

import com.example.vast_service.service.VastService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/vast")
public class VastController {

    private final VastService vastService;

    public VastController(VastService vastService) {
        this.vastService = vastService;
    }

    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public String getVast(
            @RequestParam String campaignId,
            @RequestParam String deviceId
    ) throws IOException {

        return vastService.generateVast(campaignId, deviceId);
    }
}