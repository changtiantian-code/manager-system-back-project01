package org.example.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ReportMapper {
    @MapKey("name")
    public List<Map<String, Object>> getEmpGender();

    @MapKey("pos")
    List<Map<String, Object>> getEmpJob();

    @MapKey("name")
    List<Map<String, Object>> getClassNum();

    @MapKey("name")
    List<Map<String, Object>> getStuDregee();
}
