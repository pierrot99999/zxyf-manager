package com.example.hello.service.impl;

import com.example.hello.config.OssProperties;
import com.example.hello.service.ObjectStorageService;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ObjectStorageServiceImpl implements ObjectStorageService {

    private static final Pattern SAFE_EXT = Pattern.compile("^[a-zA-Z0-9]{1,10}$");

    private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final MinioClient minioClient;
    private final OssProperties props;

    @Override
    public String upload(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("请选择要上传的文件");
        }
        if (file.getSize() > props.getMaxFileSizeBytes()) {
            throw new IllegalArgumentException(
                    "文件过大，最大允许 " + (props.getMaxFileSizeBytes() / 1024 / 1024) + "MB");
        }
        String contentType = Optional.ofNullable(file.getContentType()).orElse("").toLowerCase(Locale.ROOT);
        if (props.getAllowedContentTypes() != null && !props.getAllowedContentTypes().isEmpty()) {
            if (props.getAllowedContentTypes().stream().noneMatch(contentType::equals)) {
                throw new IllegalArgumentException("不支持的文件类型");
            }
        }

        String ct = StringUtils.hasText(contentType) ? contentType : "application/octet-stream";
        String objectKey = buildObjectKey(file.getOriginalFilename(), ct);

        try {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(props.getBucket())
                            .object(objectKey)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(ct)
                            .build());
        } catch (IOException e) {
            throw new RuntimeException("读取上传文件失败", e);
        } catch (Exception e) {
            throw new RuntimeException("对象存储上传失败: " + e.getMessage(), e);
        }

        return buildPublicUrl(objectKey);
    }

    /**
     * 扁平路径：仅 uploads/ 一级；日期时间写入文件名，避免在云存储控制台产生多级“文件夹”。
     * 示例：uploads/20260517143022-a1b2c3d4e5f6789012345678abcdef01.jpg
     */
    private String buildObjectKey(String originalFilename, String contentType) {
        String ext = extensionOf(originalFilename);
        if (ext.isBlank()) {
            ext = extensionFromContentType(contentType);
        }
        String stamp = LocalDateTime.now().format(FILE_TIME);
        String unique = UUID.randomUUID().toString().replace("-", "");
        return "uploads/" + stamp + "-" + unique + (ext.isBlank() ? "" : "." + ext);
    }

    private String extensionOf(String name) {
        if (!StringUtils.hasText(name) || !name.contains(".")) {
            return "";
        }
        String raw = name.substring(name.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        if (!SAFE_EXT.matcher(raw).matches()) {
            return "";
        }
        return raw;
    }

    private String extensionFromContentType(String contentType) {
        if (!StringUtils.hasText(contentType)) {
            return "";
        }
        return switch (contentType.toLowerCase(Locale.ROOT)) {
            case "image/jpeg", "image/jpg" -> "jpg";
            case "image/png" -> "png";
            case "image/gif" -> "gif";
            case "image/webp" -> "webp";
            default -> "";
        };
    }

    private String buildPublicUrl(String objectKey) {
        String base = props.getPublicBaseUrl().replaceAll("/+$", "");
        String bucket = props.getBucket();
        String key = objectKey.startsWith("/") ? objectKey.substring(1) : objectKey;
        return base + "/" + bucket + "/" + key;
    }
}
