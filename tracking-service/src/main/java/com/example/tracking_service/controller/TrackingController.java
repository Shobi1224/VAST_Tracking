package com.example.tracking_service.controller;

import com.example.tracking_service.service.TrackingService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/track")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @GetMapping
    public void track(
            @RequestParam String impid,
            @RequestParam String cid,
            @RequestParam String device,
            @RequestParam String event
    ) {

        System.out.println("Tracking received → impid=" + impid + " event=" + event);
        trackingService.track(impid, cid, device, event);
    }
}
