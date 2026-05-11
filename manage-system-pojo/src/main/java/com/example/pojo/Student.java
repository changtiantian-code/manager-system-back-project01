package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Integer id;
    private String name;
    private Integer degree;
    private Integer clazzId;
    private String clazzName;
    private Integer gender;
    private String no;
    private String idCard;
    private Integer isCollege;
    private String address;
    private String phone;
    private LocalDateTime gradutionDate;
    private Integer violationCount;
    private Integer violationScore;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
