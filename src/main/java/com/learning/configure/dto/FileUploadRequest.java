package com.learning.configure.dto;

import lombok.Data;

@Data
public class FileUploadRequest {
    private String userId;
    private String fileTargetType;
    private String userMobile;
}
