package com.learning.common.domain;

import lombok.Data;

@Data
public class VideoData {
    private String url;
    private String thumbnailUrl;
    //private String mimeType;
    private String provider;
}
