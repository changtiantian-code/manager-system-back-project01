package org.example.service;

import com.example.pojo.JobOptions;

import java.util.List;
import java.util.Map;

public interface ReportService {
    List<Map<String, Object>> getEmpGender();

    JobOptions getEmpJob();

    JobOptions getClassNum();

    List<Map<String, Object>> getStuDregee();
}
