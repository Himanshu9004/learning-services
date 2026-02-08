package com.learning.configure.dto;

import lombok.Data;

import java.util.Map;

@Data
public class BusinessFullResponse {
    private Map<String, Object> business;
}
