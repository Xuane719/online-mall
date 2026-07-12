package com.mall.user.service;

import com.mall.user.entity.User;

public interface UserService {
    User register(String username, String password);
    String login(String username, String password);
    User getProfile(Long userId);
}
