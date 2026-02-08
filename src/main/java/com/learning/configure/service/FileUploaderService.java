package com.learning.configure.service;

import com.learning.auth.security.AuthTokenService;
import com.learning.clients.aws.AWSS3Service;
import java.util.Objects;

import com.learning.configure.dto.FileUploadRequest;
import com.learning.configure.dto.FileUploadResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class FileUploaderService {

  private final AWSS3Service uploadFile;
  private final AuthTokenService authTokenService;

  public FileUploadResponse userFileUpload(MultipartFile file, String fileTargetType) throws Exception {
    if ((Objects.requireNonNull(file.getContentType()).contains("video"))) {
      throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Video upload not allowed");
    }
    String fileStoreKey =
        "user/"
            + authTokenService.getUserId()
            + "_"
            + authTokenService.getUserMobile().substring(authTokenService.getUserMobile().length() - 4)
            + "/"+fileTargetType;
    String filePath= this.uploadFile(file, fileStoreKey);
    String url=  uploadFile.generatePresignedUrlInDays(filePath,7 );
       return FileUploadResponse.builder().fileKey(filePath).fileUrl(url).build();
  }


    public FileUploadResponse adminFileUpload(MultipartFile file, FileUploadRequest fileUploadRequest) throws Exception {
        if ((Objects.requireNonNull(file.getContentType()).contains("video"))) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Video upload not allowed");
        }
        String fileStoreKey =
                "user/"
                        + fileUploadRequest.getUserId()
                        + "_"
                        + fileUploadRequest.getUserMobile().substring(fileUploadRequest.getUserMobile().length() - 4)
                        + "/"+fileUploadRequest.getFileTargetType();
        String filePath= this.uploadFile(file, fileStoreKey);
        String url=  uploadFile.generatePresignedUrlInDays(filePath,7 );
        return FileUploadResponse.builder().fileKey(filePath).fileUrl(url).build();
    }

  public String uploadFile(MultipartFile file, String fileStoreKey) throws Exception {
    return uploadFile.uploadFile(file, fileStoreKey);
  }

  public String generatePresignedUrl(String filePath, Integer linkExpireMinutes) throws Exception {
    if (linkExpireMinutes == null || linkExpireMinutes == 0) linkExpireMinutes = 7 * 24 * 60;
    return uploadFile.generatePresignedUrlInMinutes(filePath, linkExpireMinutes);
  }
}
