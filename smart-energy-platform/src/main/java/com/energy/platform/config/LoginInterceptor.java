package com.energy.platform.config;

import com.energy.platform.common.LoginUser;
import com.energy.platform.common.UserContext;
import com.energy.platform.common.Result;
import com.energy.platform.util.JwtUtil;
import com.energy.platform.annotation.RequireRole;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    public LoginInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // ===================== 1. 每次请求都从请求头拿 token =====================
        String token = request.getHeader("token");

        // ===================== 2. 必须校验：无 token 直接拒绝 =====================
        if (token == null || token.isBlank()) {
            return error(response, "请先登录");
        }

        // ===================== 3. 必须校验：token 是否合法 =====================
        Claims claims = jwtUtil.getTokenClaims(token);
        if (claims == null) {
            return error(response, "登录已过期或无效");
        }

        // ===================== 4. 解析用户信息存入 ThreadLocal =====================
        LoginUser user = new LoginUser();
        user.setUserId(claims.get("userId", Long.class));
        user.setUsername(claims.getSubject());
        user.setRole(claims.get("role", String.class));
        UserContext.set(user);

        // ===================== 5. 角色权限校验 =====================
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            RequireRole requireRole = handlerMethod.getMethodAnnotation(RequireRole.class);
            if (requireRole != null) {
                String needRole = requireRole.value();
                if (!user.getRole().equals(needRole)) {
                    return error(response, "权限不足，无法访问");
                }
            }
        }

        return true;
    }

    // 统一返回错误
    private boolean error(HttpServletResponse response, String msg) throws Exception {
        response.setContentType("application/json;charset=utf-8");
        Result<?> result = Result.error(msg);
        response.getWriter().write(new ObjectMapper().writeValueAsString(result));
        return false;
    }

    // 请求结束 → 清空 ThreadLocal（必须！）
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserContext.clear();
    }
}