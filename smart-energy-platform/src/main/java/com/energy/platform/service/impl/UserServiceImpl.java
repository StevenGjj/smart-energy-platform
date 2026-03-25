package com.energy.platform.service.impl;

import com.energy.platform.entity.User;
import com.energy.platform.mapper.UserMapper;
import com.energy.platform.service.UserService;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 校验加密密码 ✅
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        return user;
    }

    @Override
    public User register(User user) {
        // 1. 检查用户名是否已存在
        User exist = userMapper.findByUsername(user.getUsername());
        if (exist != null) {
            throw new RuntimeException("用户名已被注册");
        }

        // 2. 密码加密 ✅
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 3. 默认角色
        user.setRole("operator");
        user.setStatus(1);
        user.setCreateTime(LocalDateTime.now());

        return userMapper.save(user);
    }
}