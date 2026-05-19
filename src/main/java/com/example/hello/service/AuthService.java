package com.example.hello.service;

import com.example.hello.common.Result;
import com.example.hello.dto.LoginRequest;
import com.example.hello.vo.LoginResponse;

/**
 * 认证：员工登录（数据源为 emp 表）。
 */
public interface AuthService {

    /**
     * 用户名密码登录；成功返回 id、username、name、token。
     */
    Result<LoginResponse> login(LoginRequest request);
}
