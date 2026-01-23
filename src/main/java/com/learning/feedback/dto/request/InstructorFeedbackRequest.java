package com.learning.feedback.dto.request;

import com.learning.common.constants.FeedbackEnum.Sentiment;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class InstructorFeedbackRequest {

    private Integer submissionId;
    private String instructorId;
    private Double scoreAwarded;
    private Double maxScore;
    private String remarks;
    private String privateNotes;
    private Sentiment sentiment;
    private String voiceNoteUrl;
}
