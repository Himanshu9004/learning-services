package com.learning.common.domain.course;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class AdditionalProperties {
    private LocalDateTime startTime;
    private Integer durationMinutes;
    private List<String> benefits;
    private List<String> requirements;
}

