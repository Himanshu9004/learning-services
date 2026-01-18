package com.learning.configure.dto;

import lombok.Data;

import java.util.List;

@Data
public class BusinessFullResponse {
    private BusinessResponse business;
    private List<CategoryWithSubcategoriesResponse> categories;
}

