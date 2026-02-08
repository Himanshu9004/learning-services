package com.learning.configure.controller;

import com.learning.configure.dto.FileUploadRequest;
import com.learning.configure.dto.FileUploadResponse;
import com.learning.configure.service.FileUploaderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "User File Management", description = "APIs for file upload and retrieval")
@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class UserFileController {

    private final FileUploaderService fileUploaderService;

    @Operation(summary = "User Upload a file", description = "Uploads a file and returns the file key.")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public FileUploadResponse userFileUpload(@RequestParam("file") MultipartFile file, @RequestParam(name= "fileTargetType") String fileTargetType ) throws Exception {
        return fileUploaderService.userFileUpload(file,fileTargetType);
    }

    @Operation(summary = "Admin Upload a file", description = "Uploads a file and returns the file key.")
    @PostMapping(value = "/admin", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public FileUploadResponse adminFileUpload(@RequestParam("file") MultipartFile file, @RequestBody FileUploadRequest fileUploadRequest) throws Exception {
        return fileUploaderService.adminFileUpload(file, fileUploadRequest);
    }

    @Operation(summary = "Get file URL", description = "Generates a presigned URL for the given file name with an optional expiration time.")
    @GetMapping(name="/presigned-url")
    public ResponseEntity<String> generatePresignedUrl(@RequestParam String fileName, @RequestParam(required = false) Integer linkExpireMinutes) throws Exception {
        String url = fileUploaderService.generatePresignedUrl(fileName, linkExpireMinutes);
        return ResponseEntity.ok(url);
    }
}
