package org.example.service;

import com.example.pojo.Emp;
import com.example.pojo.Login;

public interface LoginService {
    void editPassword(Login login);

    Emp login(Login login);
}
