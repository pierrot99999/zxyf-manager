package com.example.hello.service.impl;

import com.example.hello.common.Result;
import com.example.hello.dto.LoginRequest;
import com.example.hello.entity.Emp;
import com.example.hello.mapper.EmpMapper;
import com.example.hello.service.AuthService;
import com.example.hello.service.JwtService;
import com.example.hello.vo.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 登录业务：按用户名查 emp，明文比对 password（与表结构默认值/现有数据一致）。
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final EmpMapper empMapper;
    private final JwtService jwtService;

    @Override
    public Result<LoginResponse> login(LoginRequest request) {
        // 空参数统一按「账号或密码错误」处理，便于接口约定与防枚举
        if (request == null || !StringUtils.hasText(request.username()) || !StringUtils.hasText(request.password())) {
            return Result.error("用户名或密码错误");
        }
        Emp emp = empMapper.selectByUsername(request.username().trim());
        if (emp == null || emp.getPassword() == null || !emp.getPassword().equals(request.password())) {
            return Result.error("用户名或密码错误");
        }
        String token = jwtService.createToken(emp);
        return Result.success(new LoginResponse(emp.getId(), emp.getUsername(), emp.getName(), token));
    }
}
