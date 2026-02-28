package com.example.tracking_service.repository;


import com.example.tracking_service.entity.VideoMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoMetricsRepository extends JpaRepository<VideoMetrics, String> {
}
