package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.dto.LoginRequest;
import com.example.hello.service.AuthService;
import com.example.hello.vo.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 员工登录：校验 emp 表账号密码，成功后签发 JWT（由 {@link com.example.hello.config.JwtAuthFilter} 校验后续请求）。
 */
@RestController
@RequiredArgsConstructor
public class LoginController {

    private final AuthService authService;

    /**
     * 登录。失败时 HTTP 仍为 200，body 中 code=0、msg=用户名或密码错误。
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
