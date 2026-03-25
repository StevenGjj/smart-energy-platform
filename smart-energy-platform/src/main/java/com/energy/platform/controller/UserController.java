package com.energy.platform.controller;

import com.energy.platform.annotation.Log;
import com.energy.platform.common.Result;
import com.energy.platform.dto.UserLoginDTO;
import com.energy.platform.entity.User;
import com.energy.platform.service.UserService;
import com.energy.platform.util.JwtUtil;
import com.energy.platform.util.UserConvert;
import com.energy.platform.vo.UserVO;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 用户登录（返回 JWT Token）
     */
    @Log("用户登录")
    @PostMapping("/login")
    public Result<?> login(@RequestBody UserLoginDTO dto) {
        User loginUser = userService.login(dto.getUsername(), dto.getPassword());
        String token = jwtUtil.createToken(
                loginUser.getId(),
                loginUser.getUsername(),
                loginUser.getRole());

        UserVO userVO = UserConvert.toVO(loginUser);

        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("user", userVO);

        return Result.success(map);
    }

    @Log("用户注册")
    @PostMapping("/register")
    public Result<?> register(@RequestBody User user) {
        User newUser = userService.register(user);
        // 转换为VO，不泄露隐私
        UserVO userVO = UserConvert.toVO(newUser);
        return Result.success(userVO);
    }
}