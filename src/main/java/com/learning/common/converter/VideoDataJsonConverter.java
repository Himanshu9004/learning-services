package com.learning.common.converter;

import com.learning.common.domain.VideoData;
import jakarta.persistence.Converter;

@Converter
public class VideoDataJsonConverter extends JsonConverter<VideoData> {

    @Override
    protected Class<VideoData> getClazz() {
        return VideoData.class;
    }
}
