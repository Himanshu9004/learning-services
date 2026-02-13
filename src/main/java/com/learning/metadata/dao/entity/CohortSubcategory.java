package com.learning.configure.dao.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Data
@Entity
@Table(name = "cohort_subcategory")
public class CohortSubcategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cohort_category_id", nullable = false)
    private Integer cohortCategoryId;

    @Column(name = "sub_category_id", nullable = false)
    private Integer subCategoryId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "slug", unique = true, length = 100)
    private String slug;

    @Column(name = "icon_url", length = 255)
    private String iconUrl;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "option_value", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private Object optionValue;

    @Column(name = "is_popular")
    private Boolean isPopular = false;

    private Integer ordering;
}

