package com.example.tracking_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(
        name = "video_event_log",
        uniqueConstraints = @UniqueConstraint(columnNames = {"impressionId", "eventType"})
)
public class VideoEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String impressionId;
    private String campaignId;
    private String deviceId;
    private String eventType;

    private LocalDateTime createdAt = LocalDateTime.now();
}