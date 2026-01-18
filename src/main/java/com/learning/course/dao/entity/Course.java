package com.learning.course.dao.entity;

import com.learning.common.domain.course.CourseIntro;
import com.learning.common.domain.course.AdditionalProperties;
import com.learning.common.domain.course.Price;
import com.learning.common.domain.course.Instructor;
import com.learning.common.domain.course.Participants;
import com.learning.common.domain.course.Feedback;
import com.learning.common.domain.course.CurriculumItem;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "courses") // Maps this class to the 'courses' collection
public class Course {
    @Id
    private String id;
    private String name;
    private String title;
    private String description;
    private String logo; // Main course logo/image URL
    private List<String> categoryIds; // References to Category IDs
    private List<String> subCategoryIds; // References to SubCategory IDs
    private String skillLevel; // e.g., "Beginner", "Intermediate", "Advanced"
    private String language;

    // Nested object for course introduction details
    private CourseIntro courseIntro;

    // Nested object for additional course properties
    private AdditionalProperties additionalProperties;

    private String mode; // e.g., "online", "offline", "hybrid"

    // Nested object for price details
    private Price price;

    // Nested object for instructor details
    private Instructor instructor;

    // Nested object for participant statistics
    private Participants participants;

    // List of feedback objects
    private List<Feedback> feedbacks;

    // List of curriculum items
    private List<CurriculumItem> curriculum;

    // Removed all nested classes. Now using separate classes from common.domain.course package
}
