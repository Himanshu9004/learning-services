package com.learning.common.domain.course;

import lombok.Data;

@Data
public class Participants {
    private int enrolled;
    private int completed;
    private int inProgress;
}

