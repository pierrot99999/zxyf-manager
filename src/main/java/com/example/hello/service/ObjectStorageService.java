package com.example.hello.service;

import org.springframework.web.multipart.MultipartFile;

public interface ObjectStorageService {

    /**
     * 上传文件并返回公网可访问 URL（path-style：{publicBase}/{bucket}/{key}）
     */
    String upload(MultipartFile file);
}
