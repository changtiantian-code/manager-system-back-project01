package org.example.service.impl;

import com.example.pojo.Emp;
import com.example.pojo.Login;
import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.LoginMapper;
import org.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class LoginServiceImpl implements LoginService {
    @Autowired
    private LoginMapper loginMapper;

    @Override
    public void editPassword(Login login) {
        log.info("修改密码: {}", login);
        String password = loginMapper.getPasswordById(Integer.valueOf(login.getId()));
        if (password.equals(login.getOldPassword())) {
            Result.success("原密码错误");
            return;
        }
        loginMapper.editPassword(login);
    }

    @Override
    public Emp login(Login login) {
        return loginMapper.login(login);
    }
}
