package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Emp {
    private Integer id;
    private String username;
    private String password;
    private String name; //姓名
    private Integer gender; // 性别
    private String phone;
    private String image;
    private LocalDateTime createTime; // 入职日期
    private LocalDateTime updateTime; // 入职日期
    private LocalDate entryDate; // 入职日期
    private String job;
    private Double salary;
    private Integer page; // 页码
    private Integer pageSize; // 分页条数


    private Integer deptId;
    private String deptName;

    private List<EmpExpr> empExprList;

}
