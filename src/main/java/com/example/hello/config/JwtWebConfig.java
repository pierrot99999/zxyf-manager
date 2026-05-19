package com.example.hello.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 启用 JWT 相关配置属性绑定。
 */
@Configuration
@EnableConfigurationProperties(JwtProperties.class)
public class JwtWebConfig {
}
