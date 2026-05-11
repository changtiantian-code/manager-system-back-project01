package org.example.service.impl;

import com.example.pojo.JobOptions;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.EmpMapper;
import org.example.mapper.ReportMapper;
import org.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class ReportServiceImpl implements ReportService {
    @Autowired
    private ReportMapper reportMapper;
    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Map<String, Object>> getEmpGender() {
        return reportMapper.getEmpGender();
    }

    @Override
    public JobOptions getEmpJob() {
        List<Map<String, Object>> list = reportMapper.getEmpJob();
        List<Object> jobList = list.stream().map(job -> job.get("pos")).toList();
        List<Object> numList = list.stream().map(job -> job.get("num")).toList();
        return new JobOptions(jobList, numList);
    }

    @Override
    public JobOptions getClassNum() {
        List<Map<String, Object>> list = reportMapper.getClassNum();
        log.info("list: {}", list);
        List<Object> keyList = list.stream().map(dataMap -> dataMap.get("name")).toList();
        List<Object> valueList = list.stream().map(dataMap -> dataMap.get("value")).toList();
        log.info("keyList: {}, valueList: {}", keyList, valueList);
        return new JobOptions(keyList, valueList);
    }

    @Override
    public List<Map<String, Object>> getStuDregee() {
        return reportMapper.getStuDregee();
    }

}
