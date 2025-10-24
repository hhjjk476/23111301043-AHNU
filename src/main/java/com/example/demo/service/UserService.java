package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    // 使用内存存储模拟数据库
    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final Map<String, String> tokens = new ConcurrentHashMap<>();
    private Long currentId = 1L;

    public UserService() {
        // 添加一些测试用户
        User testUser = new User(currentId++, "testuser", "password123", "test@example.com");
        users.put(testUser.getUsername(), testUser);
    }

    /**
     * 用户注册
     */
    public User register(User user) {
        if (users.containsKey(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }

        user.setId(currentId++);
        users.put(user.getUsername(), user);
        return user;
    }

    /**
     * 用户登录
     */
    public String login(String username, String password) {
        User user = users.get(username);
        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 生成简单token（实际项目中应使用JWT等安全机制）
        String token = generateToken();
        user.setToken(token);
        tokens.put(token, username);

        return token;
    }

    /**
     * 根据token获取用户信息
     */
    public User getUserByToken(String token) {
        String username = tokens.get(token);
        if (username == null) {
            throw new RuntimeException("无效的token");
        }

        User user = users.get(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        return user;
    }

    /**
     * 根据用户名获取用户信息
     */
    public User getUserByUsername(String username) {
        User user = users.get(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 返回用户信息但不包含密码
        User userInfo = new User();
        userInfo.setId(user.getId());
        userInfo.setUsername(user.getUsername());
        userInfo.setEmail(user.getEmail());

        return userInfo;
    }

    /**
     * 生成简单的token
     */
    private String generateToken() {
        return "token_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * 用户登出
     */
    public void logout(String token) {
        tokens.remove(token);
    }
}