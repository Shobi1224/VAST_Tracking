package com.example.tracking_service.repository;


import com.example.tracking_service.entity.VideoEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoEventRepository extends JpaRepository<VideoEvent, Long> {
}
