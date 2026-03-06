package org.example.springbootmybatisdemo.controller;

import org.example.springbootmybatisdemo.entity.User;
import org.example.springbootmybatisdemo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TestController {

    @Autowired
    private UserMapper userMapper;

    // 原有接口：查询单条、查询所有
    @GetMapping("/test/db")
    public String testDb() {
        User user = userMapper.getFirstUser();
        return "✅ 连接成功！查询到：" + user.getName() + "，" + user.getAge() + "岁";
    }
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userMapper.getAllUsers();
    }

    // 新增：POST接口 - 新增用户
    @PostMapping("/user/add")
    public String addUser(@RequestBody User user) { // @RequestBody接收JSON参数
        // 调用插入方法
        int rows = userMapper.insertUser(user);
        // 返回结果
        if (rows > 0) {
            return "✅ 新增用户成功！";
        } else {
            return "❌ 新增用户失败！";
        }
    }
}