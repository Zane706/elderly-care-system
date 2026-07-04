package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.SysUser;
import com.neusoft.elderlycaresystem.service.SysUserService;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class SysUserController {
    @Autowired
    private SysUserService userService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody SysUser loginUser, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        SysUser dbUser = userService.lambdaQuery()
                .eq(SysUser::getUsername, loginUser.getUsername())
                .eq(SysUser::getPassword, loginUser.getPassword())
                .one();
        if (dbUser != null) {
            session.setAttribute("loginUser", dbUser);
            result.put("success", true);
            result.put("message", "登录成功");
            result.put("user", dbUser);
        } else {
            result.put("success", false);
            result.put("message", "账号或密码错误");
        }
        return result;
    }

    @GetMapping("/logout")
    public Map<String, Object> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "已退出登录");
        return result;
    }

    @GetMapping("/current")
    public Map<String, Object> currentUser(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user != null) {
            result.put("success", true);
            result.put("user", user);
        } else {
            result.put("success", false);
            result.put("message", "未登录");
        }
        return result;
    }

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", userService.list());
        return result;
    }
}

