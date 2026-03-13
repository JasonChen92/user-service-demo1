package com.chenxin.study.microservices.user_service.controler;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @GetMapping("/get/{id}")
    public String getUsername(@PathVariable Integer id) {
        return "用户" + id; // 模拟返回用户名
    }
}
