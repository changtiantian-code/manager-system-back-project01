package org.example.controller;

import com.example.pojo.JobOptions;
import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {
    @Autowired
    private ReportService reportService;

    @GetMapping("/job")
    public Result getEmpJob () {
        JobOptions jobOptions = reportService.getEmpJob();
        return Result.success(jobOptions);
    }

    @GetMapping("/gender")
    public Result getEmpGender () {
        List<Map<String, Object>> genderList = reportService.getEmpGender();
        return Result.success(genderList);
    }

    @GetMapping("/classNum")
    public Result getClassNum () {
        JobOptions classNumOptions = reportService.getClassNum();
        return Result.success(classNumOptions);
    }

    @GetMapping("/stuDregee")
    public Result getStuDregee () {
        List<Map<String, Object>> stuDregeeList = reportService.getStuDregee();
        return Result.success(stuDregeeList);
    }
}
