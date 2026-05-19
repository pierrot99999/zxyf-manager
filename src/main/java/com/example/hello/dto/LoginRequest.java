package com.example.hello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * 员工登录请求体，对应接口 POST /login 的 JSON。
 *
 * @param username 用户名，对应员工表 emp.username
 * @param password 密码，对应 emp.password（与库中存储一致即可比对）
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record LoginRequest(String username, String password) {
}
