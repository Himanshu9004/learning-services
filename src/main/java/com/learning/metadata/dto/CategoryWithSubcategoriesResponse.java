package com.learning.configure.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoryWithSubcategoriesResponse {
    private CategoryResponse category;
    private List<SubCategoryResponse> subCategories;
}

