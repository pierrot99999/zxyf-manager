package com.example.hello.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * JWT 配置，对应 application.yml 中 {@code jwt.*}。
 */
@Data
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    /** HS256 密钥（UTF-8 长度建议不小于 32 字节，见 jjwt 要求） */
    private String secret = "ZxyfJwtSigningKeyMustBeAtLeast32BytesLongForHS256!!";

    /** 访问令牌过期时间（毫秒），如 86400000 = 24 小时 */
    private long expirationMs = 86_400_000L;
}
