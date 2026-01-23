package com.learning.common.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.common.Feedback;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class FeedbackConverter implements AttributeConverter<Feedback, String> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(Feedback feedback) {
        try {
            return feedback == null ? null : objectMapper.writeValueAsString(feedback);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Error converting Feedback to JSON", e);
        }
    }

    @Override
    public Feedback convertToEntityAttribute(String json) {
        try {
            return json == null || json.isEmpty() ? null : objectMapper.readValue(json, Feedback.class);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Error converting JSON to Feedback", e);
        }
    }
}
