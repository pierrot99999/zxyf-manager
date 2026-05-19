package com.example.hello.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 * Sealos / S3 兼容对象存储配置
 */
@Data
@ConfigurationProperties(prefix = "oss")
public class OssProperties {

    /** 上传使用的 endpoint（集群内建议用 Internal） */
    private String uploadEndpoint = "http://object-storage.objectstorage-system.svc.cluster.local";

    /** 浏览器可访问的外网基址（不含尾部 /） */
    private String publicBaseUrl = "https://objectstorageapi.hzh.sealos.run";

    private String accessKey = "";
    private String secretKey = "";
    private String bucket = "";

    private long maxFileSizeBytes = 2 * 1024 * 1024;

    private List<String> allowedContentTypes = new ArrayList<>(List.of("image/jpeg", "image/png"));
}
