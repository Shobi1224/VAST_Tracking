package com.example.tracking_service.service;



import com.example.tracking_service.entity.VideoEvent;
import com.example.tracking_service.entity.VideoMetrics;
import com.example.tracking_service.repository.VideoEventRepository;
import com.example.tracking_service.repository.VideoMetricsRepository;
import org.springframework.stereotype.Service;

@Service
public class TrackingService {

    private final VideoEventRepository eventRepo;
    private final VideoMetricsRepository metricsRepo;

    public TrackingService(VideoEventRepository eventRepo,
                           VideoMetricsRepository metricsRepo) {
        this.eventRepo = eventRepo;
        this.metricsRepo = metricsRepo;
    }

    public void track(String impId, String campaignId, String deviceId, String event) {

        try {
            VideoEvent videoEvent = new VideoEvent();
            videoEvent.setImpressionId(impId);
            videoEvent.setCampaignId(campaignId);
            videoEvent.setDeviceId(deviceId);
            videoEvent.setEventType(event);

            eventRepo.save(videoEvent);
        } catch (Exception e) {
            // duplicate event — ignore
            return;
        }

        VideoMetrics metrics = metricsRepo.findById(campaignId)
                .orElseGet(() -> {
                    VideoMetrics m = new VideoMetrics();
                    m.setCampaignId(campaignId);
                    return m;
                });

        switch (event) {
            case "start" -> metrics.setStartCount(metrics.getStartCount() + 1);
            case "25" -> metrics.setQ25Count(metrics.getQ25Count() + 1);
            case "50" -> metrics.setQ50Count(metrics.getQ50Count() + 1);
            case "100" -> metrics.setCompleteCount(metrics.getCompleteCount() + 1);
        }

        metricsRepo.save(metrics);
    }
}
