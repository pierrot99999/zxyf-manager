package com.example.hello.vo;

/**
 * 登录成功后的返回数据：基本信息 + JWT。
 * <p>后续请求须在 Header 中携带 {@code token: &lt;JWT&gt;}。
 *
 * @param id       员工主键
 * @param username 登录名
 * @param name     姓名
 * @param token    签发的 JWT 字符串
 */
public record LoginResponse(Integer id, String username, String name, String token) {
}
