package org.example.service;

import com.example.pojo.Emp;
import com.example.pojo.EmpParam;
import com.example.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpParam empParam);

    void deleteById(Integer id);

    void deleteByIds(List<Integer> ids);

    void addEmp(Emp emp);

    Emp getEmpById(Integer id);

    void updateEmp(Emp emp);

    List<Emp> getMaster();
}
