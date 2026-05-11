package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentParam {
    private Integer page;
    private Integer pageSize;
    private String name;
    private Integer degree;
    private Integer gender;
    private Integer clazzId;
}

