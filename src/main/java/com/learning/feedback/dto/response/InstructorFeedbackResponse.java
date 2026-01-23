package com.learning.feedback.dto.response;

import com.learning.common.Feedback;
import com.learning.common.constants.FeedbackEnum.Sentiment;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
public class InstructorFeedbackResponse {

    private Integer id;
    private Integer submissionId;
    private String instructorId;
    private Double scoreAwarded;
    private Double maxScore;
    private String remarks;
    private String privateNotes;
    private Feedback feedback ;
    private Sentiment sentiment;
    private String voiceNoteUrl;
    private Timestamp createdAt;
}
