package com.learning.clients.aws;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@Configuration
@ConfigurationProperties("aws.s3")
public class AWSConfig {
    private String bucket;
    private String bucketRegion;
    private String filePath;
    private String fileUrlExpiry;
    private String accessKey;
    private String secretKey;
    private String fileUrl;

}
