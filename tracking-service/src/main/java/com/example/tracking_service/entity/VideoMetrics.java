package com.example.tracking_service.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class VideoMetrics {

    @Id
    private String campaignId;

    private Long startCount = 0L;
    private Long q25Count = 0L;
    private Long q50Count = 0L;
    private Long completeCount = 0L;
}
