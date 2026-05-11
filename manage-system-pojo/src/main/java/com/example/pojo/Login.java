package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Login {
    private String id;
    private String username;
    private String password;
    private String token;

    private String oldPassword;
    private String newPassword;
    private String againPassword;
}
