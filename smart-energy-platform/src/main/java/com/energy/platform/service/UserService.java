package com.energy.platform.service;

import com.energy.platform.entity.User;

public interface UserService {
    User login(String username, String password);

    User register(User user);
}
