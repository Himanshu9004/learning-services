package com.learning.configure.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class FileUploadResponse {
    private String fileUrl;
    private String fileKey;
}
