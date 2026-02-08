package com.learning.clients.aws;

import java.io.IOException;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetUrlRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

@Service
@RequiredArgsConstructor
public class AWSS3Service {

    private final S3Client s3Client;
    private final S3Presigner s3Presigner;
    private final AWSConfig awsConfig;

    public String uploadFile(MultipartFile multiPartFile,String path) throws IOException {
        String fileStoreKey = path+multiPartFile.getOriginalFilename();
        try {
            PutObjectRequest putOb = PutObjectRequest.builder()
                    .bucket(awsConfig.getBucket())
                    .key(fileStoreKey)
                    .contentLength(multiPartFile.getSize())
                    .contentType(multiPartFile.getContentType())
                    .build();
            s3Client.putObject(putOb, RequestBody.fromInputStream(multiPartFile.getInputStream(), multiPartFile.getSize()));

            return fileStoreKey;
        } catch (Exception e) {
           // log.error("Error Occurred while uploading file with filePath {} is ",path, e);
            throw e;//new ApplicationException(ResponseCode.DLR_500_02.name());
        }
    }

    public String generatePresignedUrlInMinutes(String fileStoreKey, Integer minutes){
        Duration expiration = Duration.ofMinutes(minutes);
        return generatePresignedUrl(fileStoreKey, expiration);

    }
    public String generatePresignedUrlInDays(String fileStoreKey, Integer expiryDays) {
        Duration expiration = Duration.ofMinutes(expiryDays*24*60);
        return generatePresignedUrl(fileStoreKey, expiration);
    }


    /*This function return the generated preSignedUrl with or without File input with expiry in minutes*/
    public String generatePresignedUrl(String filePath, Duration expiration){

        // Create a GetObjectRequest for the specific file
        GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                .bucket(awsConfig.getBucket())
                .key(filePath)
                .build();

        // Create a PresignRequest
        GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                .signatureDuration(expiration)
                .getObjectRequest(getObjectRequest)
                .build();

        // Generate the URL
        PresignedGetObjectRequest presignedRequest = s3Presigner.presignGetObject(presignRequest);

        return presignedRequest.url().toString();
    }
    /**
     * Get Public URL (If bucket is public)
     */
    public String getPublicUrl(String fileName) {
        GetUrlRequest request = GetUrlRequest.builder()
                .bucket(awsConfig.getBucket())
                .key(fileName)
                .build();
        return s3Client.utilities().getUrl(request).toExternalForm();
    }

    private String sanitizeFileName(String originalFilename) {
        if (originalFilename == null || originalFilename.isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }

        // Extract file extension
        int dotIndex = originalFilename.lastIndexOf('.');
        String extension = dotIndex != -1 ? originalFilename.substring(dotIndex) : "";

        // Remove special characters and trim to max 30 characters before the extension
        String baseName = dotIndex != -1 ? originalFilename.substring(0, dotIndex) : originalFilename;
        baseName = baseName.replaceAll("[^a-zA-Z0-9]", "_").substring(0, Math.min(30, baseName.length()));

        return baseName + extension;
    }
}

