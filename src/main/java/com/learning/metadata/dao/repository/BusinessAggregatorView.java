package com.learning.configure.dao.repository;

public interface BusinessAggregatorView {
    Integer getBusinessId();
    String getBusinessName();
    String getBusinessLabel();
    String getBusinessType();

    Integer getCategoryId();
    String getCategoryName();
    String getCategoryLabel();
    String getCategoryType();

    Integer getSubCategoryId();
    String getSubCategoryName();
    String getSubCategoryLabel();
}

