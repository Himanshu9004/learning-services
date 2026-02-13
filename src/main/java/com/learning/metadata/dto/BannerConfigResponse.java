package com.learning.configure.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BannerConfigResponse {
    private Integer id;
    private String title;
    private String subtitle;
    private String description;
    private String ctaText;
    private String ctaHref;
    private String imageUrl;
    private String bgStyle;
    private String deviceType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
