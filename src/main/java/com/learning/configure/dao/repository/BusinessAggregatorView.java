package com.learning.configure.dao.repository;

public interface BusinessAggregatorView {
    Integer getBusinessId();
    String getBusinessName();
    String getBusinessLabel();

    Integer getCategoryId();
    String getCategoryName();
    String getCategoryLabel();

    Integer getSubCategoryId();
    String getSubCategoryName();
    String getSubCategoryLabel();
}

