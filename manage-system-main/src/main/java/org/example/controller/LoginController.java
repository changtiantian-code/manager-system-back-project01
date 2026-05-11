package org.example.controller;

import com.example.pojo.Emp;
import com.example.pojo.Login;
import com.example.pojo.Result;
import com.example.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Update;
import org.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/login")
@Slf4j
public class LoginController {
    @Autowired
    private LoginService loginService;

    @PutMapping("/editPassword")
    public Result editPassword(@RequestBody Login login) {

        log.info("修改密码: {}", login);
        log.info(login.getNewPassword(), login.getAgainPassword());
        if (!login.getNewPassword().equals(login.getAgainPassword())) {
            return Result.error("两次密码不一致");
        } else {
            loginService.editPassword(login);
            return Result.success();
        }
    }
    @PostMapping
    public Result login(@RequestBody Login login) {
        log.info("登录: {}", login);
        if (login.getUsername() == null || "".equals(login.getUsername())) {
            return Result.error("用户名不能为空");
        }
        if(login.getPassword() ==  null || "".equals(login.getPassword())) {
            return Result.error("密码不能为空");
        }
        Emp emp = loginService.login(login);
        if (emp == null) {
            return Result.error("用户名或密码错误");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", emp.getId());
        claims.put("username", emp.getUsername());
        String token = JwtUtils.generateToken(claims);
        Login loginResult = new Login();
        loginResult.setToken(token);
        loginResult.setUsername(emp.getUsername());
        loginResult.setId(emp.getId().toString());
        return Result.success(loginResult);
    }
}