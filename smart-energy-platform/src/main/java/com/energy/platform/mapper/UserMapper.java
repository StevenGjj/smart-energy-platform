package com.energy.platform.mapper;

import com.energy.platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserMapper extends JpaRepository<User, Long> {
    User findByUsername(String username);
}