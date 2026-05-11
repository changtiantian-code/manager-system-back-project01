package org.example.managesystemmain;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
@MapperScan("org.example.mapper")
@SpringBootApplication
public class ManageSystemMainApplication {

    public static void main(String[] args) {
        SpringApplication.run(ManageSystemMainApplication.class, args);
    }
}
