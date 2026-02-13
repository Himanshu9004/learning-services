package com.learning.configure.dao.repository;

public interface CohortAggregatorView {
    Integer getCohortCategoryId();
    Integer getBusinessId();
    Integer getCategoryId();
    String getCohortCategoryName();
    String getCohortCategorySlug();
    String getCohortCategoryIconUrl();
    String getCohortCategoryDescription();
    Boolean getCohortCategoryIsPopular();

    Integer getCohortSubcategoryId();
    Integer getSubCategoryId();
    String getCohortSubcategoryName();
    String getCohortSubcategorySlug();
    String getCohortSubcategoryIconUrl();
    String getCohortSubcategoryDescription();
    Object getCohortSubcategoryOptionValue();
    Boolean getCohortSubcategoryIsPopular();
}

